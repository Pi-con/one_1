package com.bdqn.points_test.entity;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.Date;
@Data
@AllArgsConstructor
@NoArgsConstructor
public class Transaction {
    private String order_number;
    private String username;
    private String product_name;
    private Integer points_cost;
    private Date created_at;
    private String status;
    private Date redemption_date;
}