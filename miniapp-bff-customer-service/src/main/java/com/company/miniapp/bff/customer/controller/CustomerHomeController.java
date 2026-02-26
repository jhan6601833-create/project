package com.company.miniapp.bff.customer.controller;

import com.company.miniapp.bff.common.api.ApiResponse;
import com.company.miniapp.bff.customer.service.CustomerHomeService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/c")
public class CustomerHomeController {

    private final CustomerHomeService customerHomeService;

    public CustomerHomeController(CustomerHomeService customerHomeService) {
        this.customerHomeService = customerHomeService;
    }

    @GetMapping("/home")
    public ApiResponse<String> home() {
        return ApiResponse.success(customerHomeService.welcomeText());
    }
}
