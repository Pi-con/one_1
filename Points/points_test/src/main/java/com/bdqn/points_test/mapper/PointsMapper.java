package com.bdqn.points_test.mapper;


import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Insert;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

import java.util.ArrayList;
import java.util.List;

/**
 * 积分管理Mapper
 * */
public interface PointsMapper {
    //绑定用户的积分信息
    @Select("SELECT * FROM users " +
            "WHERE username = #{keyword} " +
            "OR phone = #{keyword} " +
            "LIMIT 10")
    public List<UsersEntity> getUsers(String keyword);

    // 新增获取所有用户的方法
    @Select("SELECT * FROM users LIMIT #{offset},#{pageSize}") // 限制返回100条记录，避免数据量过大
    public List<UsersEntity> getAllUsers(@Param("offset") int offset,@Param("pageSize") int pageSize);

    //通过id获取用户所有数据
    @Select("SELECT * FROM users WHERE user_id = #{user_id}")
    public UsersEntity getUsersById(@Param("user_id") int user_id);

    //获取用户总记录数
    @Select("SELECT COUNT(*) FROM users")
    public int getTotalRecords();

    //获取username绑定到用户的下拉框中
    @Select("SELECT username,user_id FROM users")
    public List<UsersEntity> getUsername();

    //添加发放积分功能
    @Insert("INSERT into activity_logs(user_id,activity_type,activity_description)VALUES(#{user_id},#{activity_type},#{activity_description})")
    public int addPoints(@Param("user_id") int user_id,@Param("activity_type") String activity_type,@Param("activity_description") String activity_description);

    //通过id查询当个用户积分
    @Select("SELECT current_points FROM users WHERE user_id = #{user_id}")
    public int getPointsById(@Param("user_id") int user_id);

    //通过id修改单个用户积分
    @Insert("UPDATE users SET current_points = #{points} WHERE user_id = #{user_id}")
    public int updatePoints(@Param("user_id") int user_id,@Param("points") int points);
}