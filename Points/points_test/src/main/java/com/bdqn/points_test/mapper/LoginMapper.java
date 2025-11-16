package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Mapper;
import org.apache.ibatis.annotations.Param;
import org.apache.ibatis.annotations.Select;

/**
 * 登入Mapper接口
 * */
@Mapper
public interface LoginMapper {
    @Select("SELECT * FROM `users` where phone=#{phone} and password_hash=#{password}")
    UsersEntity loginUser(@Param("phone") String username, @Param("password") String password);
    @Select("SELECT userType FROM `users` WHERE phone=#{phone}")
    int getUsertype(@Param("phone") String phone);

    @Select("SELECT status FROM `users` WHERE phone=#{phone}")
    String getUserStatus(@Param("phone") String phone);
}
