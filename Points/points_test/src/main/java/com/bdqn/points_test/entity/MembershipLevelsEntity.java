package com.bdqn.points_test.entity;
import java.math.BigDecimal;
import java.io.Serializable;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;


/**
 * (MembershipLevels)实体类
 *
 * @author makejava
 * @since 2025-05-28 15:55:40
 */


@Data
@AllArgsConstructor
@NoArgsConstructor

public class MembershipLevelsEntity implements Serializable {
    private static final long serialVersionUID = -96496991314986262L;
/**
     * 等级ID，自增主键
     */
    private Integer levelId;

/**
     * 等级名称，唯一
     */
    private String levelName;

/**
     * 该等级所需最低积分
     */
    private Integer minPointsRequired;

/**
     * 折扣率
     */
    private BigDecimal discountRate;

/**
     * 会员权益描述
     */
    private String benefits;



}

