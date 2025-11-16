package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.*;

import java.util.Date;
import java.util.List;

/**
 * 用户管理Mapper
 * */
public interface UsersMapper {
    /**
     * 如果是老师页面显示所有
     * 搜索功能
     * @return
     */
    @Select("SELECT * FROM users " +
            "WHERE (#{status} IS NULL OR status LIKE CONCAT('%',#{status},'%')) " +
            "AND (#{register_date} IS NULL OR register_date LIKE CONCAT('%',#{register_date},'%')) " +
            "AND (#{membership_Name} IS NULL OR membership_Name LIKE CONCAT('%',#{membership_Name},'%')) " +
            "AND (#{phone} IS NULL OR phone LIKE CONCAT('%',#{phone},'%')) " +
            "AND (#{username} IS NULL OR username LIKE CONCAT('%',#{username},'%')) " +
            "ORDER BY user_id LIMIT #{offset},#{pageSize}")
    List<UsersEntity> getAll(
            @Param("offset") int offset,
            @Param("pageSize") int pageSize,
            @Param("status") String status,
            @Param("register_date") Date register_date,
            @Param("membership_Name") String membership_Name,
            @Param("phone") String phone,
            @Param("username") String username);


    List<UsersEntity> searchUser(
            @Param("offset") int offset,
            @Param("pageSize") int pageSize,
            @Param("status") String status,
            @Param("register_date") Date register_date,
            @Param("membership_Name") String membership_Name,
            @Param("phone") String phone,
            @Param("username") String username);
    /**
     * 新增用户
     * @param usersEntity
     */
        @Insert("insert into users(username,phone,password_hash,userType,`status`,avatar_url) VALUE(#{username},#{phone},#{password_hash},#{userType},#{status},#{avatar_url})")
        void UserAdd(UsersEntity usersEntity);
    /**
     * 修改状态
     * @param usersEntity
     */
    @Update("UPDATE users SET username=#{username},phone=#{phone},status=#{status},membership_Name=#{membership_Name} where user_id=#{user_id}")
    UsersEntity UserStatus(UsersEntity usersEntity);

    /**
     * 根据id获取数据
     * @param usersEntity
     * @return
     */
    @Select("SELECT * FROM `users` where user_id=#{user_id}")
    List<UsersEntity> getByUsername(UsersEntity usersEntity);

    @Update("UPDATE users SET `status`=#{status} WHERE user_id=#{user_id}")
    void UpdateStatus(String status,int user_id);

    // 根据用户ID查询当前可用积分
    @Select("SELECT current_points FROM users WHERE user_id = #{userId}")
    Integer findCurrentPointsById(@Param("userId") Integer userId);

    // 根据用户ID修改当前可用积分
    @Update("UPDATE users SET current_points = #{newPoints} WHERE user_id = #{userId}")
    int updateCurrentPointsById(
            @Param("userId") Integer userId,
            @Param("newPoints") Integer newPoints
    );

 }
