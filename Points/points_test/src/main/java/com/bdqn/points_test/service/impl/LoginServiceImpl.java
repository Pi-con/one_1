package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.LoginMapper;
import com.bdqn.points_test.service.LoginService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

/**
 * 登入Service实现接口
 * */

@Service
public class LoginServiceImpl implements LoginService {
    @Autowired
    private LoginMapper loginMapper;

    @Override
    public UsersEntity loginUser(String phone, String password) {
        return loginMapper.loginUser(phone,password);
    }

    @Override
    public int getUsertype(String phone) {
        return loginMapper.getUsertype(phone);
    }

    @Override
    public String getUserStatus(String phone) {
        return loginMapper.getUserStatus(phone);
    }
}
