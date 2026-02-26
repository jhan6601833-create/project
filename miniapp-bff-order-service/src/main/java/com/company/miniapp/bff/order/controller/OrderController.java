package com.company.miniapp.bff.order.controller;

import com.company.miniapp.bff.common.api.ApiResponse;
import com.company.miniapp.bff.order.service.OrderService;
import jakarta.validation.constraints.NotBlank;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@Validated
@RestController
@RequestMapping("/order")
public class OrderController {

    private final OrderService orderService;

    public OrderController(OrderService orderService) {
        this.orderService = orderService;
    }

    @PostMapping("/create")
    public ApiResponse<String> createOrder(
            @RequestParam @NotBlank String userId,
            @RequestParam @NotBlank String skuId) {
        return ApiResponse.success(orderService.createOrder(userId, skuId));
    }
}
