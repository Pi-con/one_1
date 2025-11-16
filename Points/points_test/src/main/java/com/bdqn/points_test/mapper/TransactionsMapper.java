package com.bdqn.points_test.mapper;

import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.entity.Transaction;
import org.apache.ibatis.annotations.*;

import java.util.List;

public interface TransactionsMapper {
    @Select("SELECT r.order_number,username,product_name,points_cost,created_at,r.`status` from users as u,redemptions as r,products as p where r.user_id=u.user_id and r.product_id=p.product_id")
    @Results({
            @Result(property = "order_number", column = "order_number"),
            @Result(property = "username", column = "username"),
            @Result(property = "product_name", column = "product_name"),
            @Result(property = "points_cost", column = "points_cost"),
            @Result(property = "created_at", column = "created_at"),
            @Result(property = "status", column = "status")
    })
    List<Transaction> getAll();


    @Select("SELECT r.order_number,username,product_name,points_cost,created_at,r.`status` " +
            "from users as u,redemptions as r,products as p " +
            "where r.user_id=u.user_id and r.product_id=p.product_id and order_number like:%order_number% OR  product_name LIKE:%product_name% ")
    @Results({
            @Result(property = "order_number", column = "order_number"),
            @Result(property = "username", column = "username"),
            @Result(property = "product_name", column = "product_name"),
            @Result(property = "points_cost", column = "points_cost"),
            @Result(property = "created_at", column = "created_at"),
            @Result(property = "status", column = "status")
    })
    List<Transaction> getMoHu(@Param("order_number")String order_number,
                              @Param("product_name")String product_name);

    @Insert("INSERT INTO redemptions(order_number, user_id, product_id, points_spent, status, notes) " +
            "VALUES(#{order_number}, #{user_id}, #{product_id}, #{points_spent},#{status}, #{notes})")
    int add(RedemptionsEntity entity);
    //兑换商品后添加商品记录
    @Insert("insert into point_transactions(user_id,points_change,transaction_date,description) values(#{user_id},#{points_change},#{transaction_date},#{description})")
    int addTransactions(PointTransactionsEntity pointTransactionsEntity);










}