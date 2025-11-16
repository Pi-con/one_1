package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Select;

import java.util.List;

/**
 * 仪表盘Mapper接口
 * */

public interface DashboardMapper {
    /**
     * 获取总用户数
     * @return
     */
    @Select("SELECT COUNT(username) FROM `users` where userType=0")
    int getUserCount();

    /**
     * 获取积分余额
     * @param user_id
     * @return
     */
    @Select("SELECT current_points FROM users where user_id=#{user_id}")
    int getCurrent_points(int user_id);

    @Select("SELECT COUNT(*) FROM `point_transactions` where user_id=#{user_id}")
    int getExchange(int user_id);
}
