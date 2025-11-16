package com.bdqn.points_test;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
@MapperScan("com.bdqn.points_test.mapper")
public class PointsTestApplication {
    public static void main(String[] args) {
        SpringApplication.run(PointsTestApplication.class, args);
    }

}
