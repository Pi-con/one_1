package com.bdqn.points_test.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.io.Serializable;
import java.util.Date;


/**
 * (Redemptions)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class RedemptionsEntity implements Serializable {
    private static final long serialVersionUID = 536168896832123222L;
/**
     * 兑换ID，自增主键
     */
    private Integer redemptionId;

/**
     * 订单号，唯一
     */
    private String order_number;

/**
     * 用户ID，外键关联users表
     */
    private Integer user_id;

/**
     * 产品ID，外键关联products表
     */
    private Integer product_id;

/**
     * 花费的积分
     */
    private Integer points_spent;

/**
     * 兑换日期，默认为当前时间
     */
    private Date redemption_date;

/**
     * 状态(completed/pending/failed)
     */
    private Object status;

/**
     * 备注信息
     */
    private String notes;



}

