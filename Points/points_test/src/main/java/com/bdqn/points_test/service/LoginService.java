package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.UsersEntity;
import org.apache.ibatis.annotations.Param;

/**
 * 登入Service接口
 * */
public interface LoginService {
    UsersEntity loginUser(String phone,String password);
    int getUsertype(String phone);

    String getUserStatus(String phone);
}
