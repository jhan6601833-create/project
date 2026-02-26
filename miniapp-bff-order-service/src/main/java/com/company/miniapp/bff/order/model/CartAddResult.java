package com.company.miniapp.bff.order.model;

public record CartAddResult(String userId, String cartId, String skuId, int quantity, String message) {
}
