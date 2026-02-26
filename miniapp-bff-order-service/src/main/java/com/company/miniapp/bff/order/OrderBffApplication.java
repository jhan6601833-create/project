package com.company.miniapp.bff.order;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.company.miniapp.bff")
public class OrderBffApplication {

    public static void main(String[] args) {
        SpringApplication.run(OrderBffApplication.class, args);
    }
}
