package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.UsersEntity;

import java.util.List;

/**
 * 积分管理Service接口
 * */

public interface PointsService {
    //绑定用户的积分信息
    public List<UsersEntity> getUsers(String keyword);
    //绑定用户的积分信息查询全部（默认显示）
    public List<UsersEntity> getAllUsers(int offset,int pageSize);
    //通过id获取用户所有数据
    public UsersEntity getUsersById(int user_id);
    //获取用户总记录数
    public int getTotalRecords();
    //获取用户名
    public List<UsersEntity> getUsername();
    //发放积分
    public int addPoints(int user_id,String activity_type,String activity_description);
    //通过id查询当个用户积分
    public int getPointsById(int user_id);
    //通过id修改单个用户积分
    public int updatePoints(int user_id,int points);
}
