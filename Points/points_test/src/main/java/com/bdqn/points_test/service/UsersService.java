package com.bdqn.points_test.service;

import com.bdqn.points_test.entity.UsersEntity;
import org.springframework.stereotype.Service;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.Date;
import java.util.List;

/**
 * 用户管理Service接口
 * */
public interface UsersService {

    /**
     * 如果是老师页面显示所有
     * @return
     */
    List<UsersEntity> getAll(int offset, int pageSize , String status, Date register_date,
                             String membership_Name, String phone, String username);



    List<UsersEntity> searchUser(int offset, int pageSize , String status, Date register_date,
                                 String membership_Name, String phone, String username);
    /**
     * 新增用户
     * @param usersEntity
     */
    void UserAdd(UsersEntity usersEntity);

    /**
     * 修改
     * @param usersEntity
     */
    UsersEntity UserStatus(UsersEntity usersEntity);

    /**
     *
     * @param usersEntity
     * @return
     */

    /**
     * 增加头像文件上传
     * @param active_url
     */
    void addActive_url(String active_url);


    void UpdateStatus(String status,int user_id);

    Integer findCurrentPointsById( Integer userId);

}
