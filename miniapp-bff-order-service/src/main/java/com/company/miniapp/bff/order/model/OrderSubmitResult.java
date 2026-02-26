package com.company.miniapp.bff.order.model;

public record OrderSubmitResult(String orderId, String userId, String orderCenterStatus, String message) {
}
