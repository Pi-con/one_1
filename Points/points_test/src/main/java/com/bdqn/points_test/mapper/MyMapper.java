package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.ActivityLogsEntity;
import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.*;

import java.util.List;

/**
 * 我的Mapper
 * */
public interface MyMapper {
    @Update({"UPDATE users SET username=#{username},phone=#{phone},membership_Name=#{membership_Name},password_hash=#{password_hash} WHERE user_id=#{user_id}"})
    void update(UsersEntity user);

    @Select("SELECT * FROM activity_logs WHERE user_id = #{user_id} ORDER BY activity_date DESC LIMIT 5")
    List<ActivityLogsEntity> getRecentActivitiesByUserId(@Param("user_id") int user_id);

    // 根据用户ID获取当前头像URL
    @Select("SELECT * FROM users WHERE user_id = #{userId}")
    UsersEntity getAvatarUrl(@Param("userId") Long userId);

    // 更新用户头像URL
    @Update("UPDATE users SET avatar_url = #{avatarUrl} WHERE user_id = #{userId}")
    int updateAvatarUrl(@Param("userId") Long userId, @Param("avatarUrl") String avatarUrl);

    // 检查用户是否存在
    @Select("SELECT COUNT(*) FROM users WHERE user_id = #{userId}")
    int checkUserExists(@Param("userId") Long userId);

    //绑定最近活动
    @Select("SELECT transaction_date,description FROM `point_transactions` WHERE user_id = #{userId}")
    List<PointTransactionsEntity> getActivityById(@Param("userId") Long userId);
}
