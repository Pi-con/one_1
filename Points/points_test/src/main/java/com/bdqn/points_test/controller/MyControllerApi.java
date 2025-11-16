package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.ActivityLogsEntity;
import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.mapper.UsersMapper;
import com.bdqn.points_test.service.LoginService;
import com.bdqn.points_test.service.MyService;
import com.bdqn.points_test.service.UsersService;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

/**
 * 我的RestController用作数据传输
 * */
@RestController
@RequestMapping("/MyApi")
public class MyControllerApi {
    @Autowired
    private MyService myService;
    @Autowired
    private UsersMapper usersMapper;

    @GetMapping("/list")
    public ResponseEntity<?> getUserInfo(@RequestParam("userId") int userId) {
        try {
            // 获取用户最近活动
            List<ActivityLogsEntity> activities = myService.getRecentActivitiesByUserId(userId);

            Map<String, Object> response = new HashMap<>();
            response.put("activities", activities);

            return ResponseEntity.ok(response);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(("系统错误"));
        }
    }
    public MyControllerApi(MyService myService) {
        this.myService = myService;
    }

    @PostMapping("/uploadAvatar")
    public Map<String, Object> uploadAvatar(
            @RequestParam("avatar") MultipartFile file,
            @RequestParam("userId") Long userId) {
        return myService.uploadAvatar(userId, file);
    }
    @PostMapping("/getCurrentAvatar")
    public UsersEntity getCurrentAvatar(@RequestParam("userId") Long userId) {
        System.out.println(userId);
        return myService.getCurrentAvatar(userId);
    }

    @RequestMapping("/upUsers")
    public Object upUsers(@RequestBody UsersEntity usersEntity){
        Map<String, Object> UsersMap = new HashMap<>();
        try {
            myService.update(usersEntity);
            UsersMap.put("success",true);
            UsersMap.put("msg","修改成功");
        }catch (Exception e){
            UsersMap.put("success",false);
            UsersMap.put("msg","修改失败"+e.getMessage());
        }
        return UsersMap;


    }
    @RequestMapping("/getActivityById")
    public Object getActivityById(@RequestParam("userId") Long userId) {
        return myService.getActivityById(userId);
    }
}
