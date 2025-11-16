package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.entity.Transaction;
import com.bdqn.points_test.mapper.TransactionsMapper;
import com.bdqn.points_test.mapper.UsersMapper;
import com.bdqn.points_test.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 兑换记录Service实现接口
 * */
@Service
public class TransactionsServiceImpl implements TransactionsService {
    @Autowired
    private TransactionsMapper transactionsMapper;

    @Autowired
    private UsersMapper usersMapper;

    @Override
    public List<Transaction> getAll() {
        return transactionsMapper.getAll();
    }

    @Override
    public List<Transaction> getMoHu(String order_number, String product_name) {
        return transactionsMapper.getMoHu(order_number, product_name);
    }

    @Override
    public int add(RedemptionsEntity redemptionsEntity) {
        Integer currentPointsById = usersMapper.findCurrentPointsById(redemptionsEntity.getUser_id());
        if(currentPointsById < redemptionsEntity.getPoints_spent()){
            return -1;
        }

        usersMapper.updateCurrentPointsById(redemptionsEntity.getUser_id(), currentPointsById - redemptionsEntity.getPoints_spent());

        return transactionsMapper.add(redemptionsEntity);
    }

    @Override
    public int addTransactions(PointTransactionsEntity pointTransactionsEntity) {
        return transactionsMapper.addTransactions(pointTransactionsEntity);
    }
}
