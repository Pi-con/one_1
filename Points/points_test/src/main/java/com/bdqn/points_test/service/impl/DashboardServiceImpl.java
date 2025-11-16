package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.DashboardMapper;
import com.bdqn.points_test.service.DashboardService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

/**
 * 仪表盘Service实现接口
 * */
@Service
public class DashboardServiceImpl implements DashboardService {
    @Autowired
    private DashboardMapper dashboardMapper;

    @Override
    public int getUserCount() {
        return dashboardMapper.getUserCount();
    }

    @Override
    public int getCurrent_points(int user_id) {
        return dashboardMapper.getCurrent_points(user_id);
    }

    @Override
    public int getExchange(int user_id) {
        return dashboardMapper.getExchange(user_id);
    }
}
