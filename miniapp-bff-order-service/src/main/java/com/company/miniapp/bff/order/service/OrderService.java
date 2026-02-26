package com.company.miniapp.bff.order.service;

import org.springframework.stereotype.Service;

@Service
public class OrderService {

    public String createOrder(String userId, String skuId) {
        return "order-created:user=" + userId + ",sku=" + skuId;
    }
}
