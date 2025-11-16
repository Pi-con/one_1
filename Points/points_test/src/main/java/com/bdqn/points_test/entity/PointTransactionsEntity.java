package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import com.fasterxml.jackson.annotation.JsonFormat;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (PointTransactions)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class PointTransactionsEntity implements Serializable {
    private static final long serialVersionUID = 115966326309166053L;
/**
     * 交易ID，自增主键
     */
    private Integer transaction_id;

/**
     * 外键关联users表
     */
    private Integer user_id;

/**
     * 积分变动值(正为增加，负为减少)
     */
    private Integer points_change;

/**
     * 交易类型(earn/spend/adjust/expire)
     */
    private Object transaction_type;

/**
     * 交易时间，默认为当前时间
     */
    @JsonFormat(pattern = "yyyy-MM-dd HH:mm:ss", timezone = "GMT+8")
    private Date transaction_date;

/**
     * 交易描述
     */
    private String description;

/**
     * 相关活动
     */
    private String related_activity;



}

