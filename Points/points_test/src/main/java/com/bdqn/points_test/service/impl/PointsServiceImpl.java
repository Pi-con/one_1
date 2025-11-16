package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.PointsMapper;
import com.bdqn.points_test.service.PointsService;
import com.bdqn.points_test.util.PageUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import org.springframework.ui.Model;

import java.util.Collections;
import java.util.List;

/**
 * 积分管理Service实现接口
 * */
@Service
public class PointsServiceImpl implements PointsService {
    @Autowired
    private PointsMapper pointsMapper;
    PageUtil pageUtil = new PageUtil();
    @Override
    public List<UsersEntity> getUsers(String keyword) {
        return pointsMapper.getUsers(keyword);
    }

    @Override
    public List<UsersEntity> getAllUsers(int offset, int pageSize) {
        return pointsMapper.getAllUsers((offset-1)*pageSize,  pageSize);
    }

    @Override
    public UsersEntity getUsersById(int user_id) {
        return pointsMapper.getUsersById(user_id);
    }

    @Override
    public int getTotalRecords() {
        pageUtil.setSumRecording(pointsMapper.getTotalRecords());
        return pointsMapper.getTotalRecords();
    }

    @Override
    public List<UsersEntity> getUsername() {
        return pointsMapper.getUsername();
    }

    @Override
    public int addPoints(int user_id, String activity_type, String activity_description) {
        return  pointsMapper.addPoints(user_id,activity_type,activity_description);
    }

    @Override
    public int getPointsById(int user_id) {
        return  pointsMapper.getPointsById(user_id);
    }

    @Override
    public int updatePoints(int user_id, int points) {
        return  pointsMapper.updatePoints(user_id,points);
    }
}
