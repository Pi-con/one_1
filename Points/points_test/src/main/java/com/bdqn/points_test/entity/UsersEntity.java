package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (Users)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:39
 */


@Data
@AllArgsConstructor
@NoArgsConstructor
public class UsersEntity implements Serializable {
    private static final long serialVersionUID = 250512017042594117L;
/**
     * 用户ID，自增主键
     */
    private Integer user_id;

/**
     * 用户名
     */
    private String username;

/**
     * 手机号
     */
    private String phone;

/**
     * 密码哈希值
     */
    private String password_hash;

/**
     * 头像URL
     */
    private String avatar_url;

/**
     * 注册日期，默认为当前时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date register_date;

/**
     * 最后登录时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date last_login;

/**
     * 状态(active/disabled)
     */
    private Object status;

/**
     * 会员等级(normal/silver/gold/platinum)
     */
    private Object membership_Name;

/**
     * 是否已验证(0/1)
     */
    private Boolean verified;

/**
     * 累计获得积分
     */
    private int total_points_earned;

/**
     * 当前可用积分
     */
    private int current_points;

    /**
     * 类型
     */
    private int userType;
/**
     * 已花费积分
     */
    private int points_spent;

    private MembershipLevelsEntity membershipLevelsEntity;


}

