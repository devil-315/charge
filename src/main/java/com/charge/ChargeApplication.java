package com.charge;

import org.mybatis.spring.annotation.MapperScan;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

/**
 * ClassName：ChargeApplication
 *
 * @author: Devil
 * @Date: 2025/9/9
 * @Description:
 * @version: 1.0
 */
@SpringBootApplication(scanBasePackages = "com.charge")
@MapperScan("com.charge.mappers")
@EnableScheduling
public class ChargeApplication {
    public static void main(String[] args) {
        SpringApplication.run(ChargeApplication.class, args);
    }
}
