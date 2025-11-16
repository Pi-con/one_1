package com.bdqn.points_test.service.impl;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.UsersMapper;
import com.bdqn.points_test.service.UsersService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.web.multipart.MultipartFile;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.Collections;
import java.util.Date;
import java.util.List;
import java.util.UUID;

/**
 * 用户管理Service实现接口
 * */
@Service

public class UsersServiceImpl implements UsersService {
    @Autowired
    UsersMapper usersMapper;

    @Override
    public List<UsersEntity> getAll(int offset, int pageSize,String status, Date register_date,
                                    String membership_Name, String phone, String username) {
        return usersMapper.getAll((offset-1)*pageSize, pageSize,status,register_date,membership_Name,phone,username);
    }

    @Override
    public List<UsersEntity> searchUser(int offset, int pageSize,String status, Date register_date, String membership_Name, String phone, String username) {
        return usersMapper.searchUser((offset-1)*pageSize, pageSize,status,register_date,membership_Name,phone,username);
    }

    @Override
    public void UserAdd(UsersEntity usersEntity) {
        usersMapper.UserAdd(usersEntity);
    }

    @Override
    public UsersEntity UserStatus(UsersEntity usersEntity) {
        return usersMapper.UserStatus(usersEntity);
    }





    @Override
    public void addActive_url(String active_url) {

    }

    @Override
    public void UpdateStatus(String status, int user_id) {
        usersMapper.UpdateStatus(status,1);
    }

    public Integer findCurrentPointsById(Integer userId) {
        return usersMapper.findCurrentPointsById(userId);
    }

}
