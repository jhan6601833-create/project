package com.company.miniapp.bff.order.model;

import java.math.BigDecimal;

public record CheckoutDisplay(String orderId,
                              String userId,
                              BigDecimal amount,
                              String currency,
                              String payableTitle,
                              String status) {
}
