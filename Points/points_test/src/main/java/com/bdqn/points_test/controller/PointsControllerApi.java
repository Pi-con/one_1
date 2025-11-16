package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.UsersEntity;
import com.bdqn.points_test.service.PointsService;
import com.bdqn.points_test.util.PageUtil;
import org.apache.ibatis.annotations.Param;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.io.UnsupportedEncodingException;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;

/**
 * 积分管理RestController用作数据传输
 * */
@RestController
@RequestMapping("/PointsApi")
public class PointsControllerApi {
    @Autowired
    private PointsService pointsService;
    PageUtil pageUtil = new PageUtil();
    @RequestMapping("/getUsers")
    public Object getUsers(@RequestParam String keyword){
        try {
            keyword = URLDecoder.decode(keyword, "UTF-8");
        } catch (UnsupportedEncodingException e) {
            throw new RuntimeException(e);
        }
        return pointsService.getUsers(keyword);
    }

    // 新增获取所有用户的接口
    @RequestMapping("/getAllUsers")
    public Object getAllUsers(@RequestParam(defaultValue = "1") int offset){
        return pointsService.getAllUsers(offset,pageUtil.getPageSize());
    }
    //添加发放积分的接口
    @RequestMapping("/addPoints")
    public Map<String,Object> addPoints(@RequestParam int user_id, @RequestParam String activity_type, @RequestParam String activity_description, @RequestParam int points){
        int i= pointsService.addPoints(user_id,activity_type,activity_description);
        int sumPoints= pointsService.getPointsById(user_id);
        System.out.println("当前积分"+sumPoints);
        pointsService.updatePoints(user_id,sumPoints+points);
        System.out.println("积分：：："+sumPoints+points);
        Map<String,Object> map=new HashMap<>();
        if (i>0){
            map.put("msg", "发放成功");
        }else {
            map.put("msg", "发放失败");
        }
        return map;
    }
    //与addPoints接口相同但是积分设置不同
    @RequestMapping("/addPoints_p2")
    public Map<String,Object> addPoints_p2(@RequestParam int user_id, @RequestParam String activity_type, @RequestParam String activity_description, @RequestParam int points){
        int i= pointsService.addPoints(user_id,activity_type,activity_description);
        pointsService.updatePoints(user_id,points);
        Map<String,Object> map=new HashMap<>();
        if (i>0){
            map.put("msg", "调整成功");
        }else {
            map.put("msg", "调整失败");
        }
        return map;
    }
    //点击调整获取用户的信息绑定到页面当中（通过id进行绑定数据）
    @RequestMapping("/getUsersById")
    public Object getUsersById(@RequestParam int user_id){
        return pointsService.getUsersById(user_id);
    }
}
