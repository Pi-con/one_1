package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.UsersService;
import com.bdqn.points_test.util.PageUtil;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.format.annotation.DateTimeFormat;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

/**
 * 用户管理RestController用作数据传输
 * */
@RestController
@RequestMapping("/UsersApi")
public class UsersControllerApi {
    @Autowired
    UsersService usersService;
    PageUtil pageUtil = new PageUtil();

    /**
     * 显示查询全部
     * @return
     */
    @RequestMapping("/UsersListAll")
    public Object ListAll(
            @RequestParam(defaultValue = "1") int offset,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date register_date,
            @RequestParam(required = false) String membership_Name,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String username) {
        return usersService.getAll(offset, pageUtil.getPageSize(), status, register_date, membership_Name, phone, username);
    }

    /**
     *
     */
/*    @RequestMapping("/searchUser")
    public Object searchUser(
            @RequestParam(defaultValue = "1") int offset,
            @RequestParam(required = false) String status,
            @RequestParam(required = false) @DateTimeFormat(pattern = "yyyy-MM-dd") Date register_date,
            @RequestParam(required = false) String membership_Name,
            @RequestParam(required = false) String phone,
            @RequestParam(required = false) String username) {
        return usersService.searchUser(offset,pageUtil.getPageSize(),status,register_date,membership_Name,phone,username);
    }*/
    /**
     * 添加功能
     * @param usersEntity
     * @return
     */
    @RequestMapping("/addUser")
    public Object addUser(@RequestBody UsersEntity usersEntity) {
        System.out.println("这是我获取到的所有值："+usersEntity);
        Map<String,Object> map = new HashMap<>();
        try {
            usersService.UserAdd(usersEntity);
            map.put("success",true);
            map.put("msg","添加成功");
        }catch (Exception e){
            map.put("success",false);
            map.put("msg","添加失败"+e.getMessage());
        }
        return map;
    }


    /**
     * 修改状态功能
     * @param usersEntity
     * @return
     */
    @RequestMapping("/UpStatus")
    public Object UpStatus(@RequestBody UsersEntity usersEntity){
        Map<String,Object> map = new HashMap<>();
        try {
            usersService.UserStatus(usersEntity);
            map.put("success",true);
            map.put("msg","修改成功");
        }catch (Exception e){
            map.put("success",false);
            map.put("msg","修改失败"+e.getMessage());
        }
        return map;
    }

    @RequestMapping("/status")
    public Object status(@Param("status") String status,@Param("user_id") int user_id){
        Map<String,Object> map = new HashMap<>();
        try {
            usersService.UpdateStatus(status, user_id);
            System.out.println("我的id是："+user_id);
            System.out.println("我的状态是："+status);
            map.put("success",true);
            map.put("msg","修改成功");
        }catch (Exception e){
            map.put("success",false);
            map.put("msg","修改失败"+e.getMessage());
        }
        return map;
    }

    @GetMapping("/getCurrentPoints/{userId}")
    public ResponseEntity<Map<String, Integer>> getCurrentPoints(@PathVariable Integer userId) {
        Integer points = usersService.findCurrentPointsById(userId);
        return ResponseEntity.ok(Collections.singletonMap("currentPoints", points));
    }


}
