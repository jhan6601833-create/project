package com.company.miniapp.bff.order.controller;

import com.company.miniapp.bff.common.api.ApiResponse;
import com.company.miniapp.bff.order.model.CartAddResult;
import com.company.miniapp.bff.order.model.CheckoutDisplay;
import com.company.miniapp.bff.order.model.OrderSubmitResult;
import com.company.miniapp.bff.order.model.PayResult;
import com.company.miniapp.bff.order.service.OrderService;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Positive;
import org.springframework.validation.annotation.Validated;
import org.springframework.web.bind.annotation.GetMapping;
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

    @PostMapping("/cart/add")
    public ApiResponse<CartAddResult> addToCart(
            @RequestParam @NotBlank String token,
            @RequestParam @NotBlank String skuId,
            @RequestParam(defaultValue = "1") @Positive int quantity) {
        return ApiResponse.success(orderService.addToCart(token, skuId, quantity));
    }

    @PostMapping("/submit")
    public ApiResponse<OrderSubmitResult> submitOrder(
            @RequestParam @NotBlank String token,
            @RequestParam @NotBlank String cartId,
            @RequestParam @NotBlank String addressId) {
        return ApiResponse.success(orderService.submitOrder(token, cartId, addressId));
    }

    @GetMapping("/checkout")
    public ApiResponse<CheckoutDisplay> checkout(
            @RequestParam @NotBlank String token,
            @RequestParam @NotBlank String orderId) {
        return ApiResponse.success(orderService.checkout(token, orderId));
    }

    @PostMapping("/pay")
    public ApiResponse<PayResult> pay(
            @RequestParam @NotBlank String token,
            @RequestParam @NotBlank String orderId,
            @RequestParam @NotBlank String payChannel) {
        return ApiResponse.success(orderService.pay(token, orderId, payChannel));
    }
}
