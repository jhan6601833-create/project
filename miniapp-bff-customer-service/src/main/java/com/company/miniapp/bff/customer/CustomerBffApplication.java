package com.company.miniapp.bff.customer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.company.miniapp.bff")
public class CustomerBffApplication {

    public static void main(String[] args) {
        SpringApplication.run(CustomerBffApplication.class, args);
    }
}
