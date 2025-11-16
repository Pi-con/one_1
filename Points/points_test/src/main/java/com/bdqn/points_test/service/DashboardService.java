package com.bdqn.points_test.service;


import com.bdqn.points_test.entity.UsersEntity;

import java.util.List;

/**
 * 仪表盘Service接口
 * */
public interface DashboardService {
    //获取学生人数
    int getUserCount();

    int getCurrent_points(int user_id);

    int getExchange(int user_id);
}
