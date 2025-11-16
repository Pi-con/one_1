package com.bdqn.points_test.entity;
import java.util.Date;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (Products)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class ProductsEntity implements Serializable {
    private static final long serialVersionUID = 752179312978021910L;
/**
     * 产品ID，自增主键
     */
    private Integer productId;

/**
     * 产品名称
     */
    private String productName;

/**
     * 产品描述
     */
    private String description;

/**
     * 兑换所需积分
     */
    private Integer pointsCost;

/**
     * 产品类型(coupon/physical_gift/service)
     */
    private Object productType;

/**
     * 库存数量
     */
    private Integer stockQuantity;

/**
     * 产品图片URL
     */
    private String imageUrl;

/**
     * 状态(active/inactive)
     */
    private Object status;

/**
     * 创建时间，默认为当前时间
     */
    private Date createdAt;

/**
     * 更新时间
     */
    private Date updatedAt;



}

