package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (ActivityLogs)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class ActivityLogsEntity implements Serializable {
    private static final long serialVersionUID = -44791551999008761L;
/**
     * 日志ID，自增主键
     */
    private Integer log_id;

/**
     * 用户ID，外键关联users表
     */
    private Integer user_id;

/**
     * 活动类型(如登录、兑换等)
     */
    private String activity_type;

/**
     *  活动描述
     */
    private String activity_description;

/**
     * 活动发生时间，默认为当前时间
     */
    private Date activity_date;

/**
     * 用户IP地址
     */
    private String ip_address;

    private UsersEntity usersEntity;



}

