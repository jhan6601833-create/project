package com.company.miniapp.bff.order.model;

public record PayResult(String orderId, String paymentNo, String payChannel, String payStatus, String redirectUrl) {
}
