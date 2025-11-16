package com.bdqn.points_test.controller;

import com.bdqn.points_test.entity.PointTransactionsEntity;
import com.bdqn.points_test.entity.RedemptionsEntity;
import com.bdqn.points_test.service.TransactionsService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;

/**
 * 兑换记录RestController用作数据传输
 * */
@RestController
@RequestMapping("/transactions")
public class TransactionsControllerApi {
    @Autowired
    TransactionsService transactionsService;
    @GetMapping("/list")
    public Object getAll() {
        return transactionsService.getAll();
    }

    @PostMapping("/transactions/add")
    public ResponseEntity<Map<String, Object>> addRedemption(@RequestBody RedemptionsEntity redemption) {
        try {
            // 执行数据库插入逻辑（需确保 userId、productId、pointsSpent 非空）
            transactionsService.add(redemption);
            return ResponseEntity.ok(Collections.singletonMap("success", true));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(Collections.singletonMap("message", "兑换失败：" + e.getMessage()));
        }
    }
    @RequestMapping("/addTransactions")
    public int addTransactions(@RequestBody PointTransactionsEntity pointTransactionsEntity){
        return transactionsService.addTransactions(pointTransactionsEntity);
    }

}
