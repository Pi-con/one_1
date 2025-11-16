package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.entity.Transaction;

import java.util.List;

/**
 * 兑换记录Service接口
 * */
public interface TransactionsService {
    List<Transaction> getAll();
    List<Transaction> getMoHu(String order_number,
                              String product_name);
    int add(RedemptionsEntity redemptionsEntity);

    int addTransactions(PointTransactionsEntity pointTransactionsEntity);
}
