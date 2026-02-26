package com.company.miniapp.bff.order.service;

import com.company.miniapp.bff.order.client.OrderCenterClient;
import com.company.miniapp.bff.order.client.PassportServiceClient;
import com.company.miniapp.bff.order.client.PaymentServiceClient;
import com.company.miniapp.bff.order.model.CartAddResult;
import com.company.miniapp.bff.order.model.CheckoutDisplay;
import com.company.miniapp.bff.order.model.OrderSubmitResult;
import com.company.miniapp.bff.order.model.PayResult;
import org.springframework.stereotype.Service;

@Service
public class OrderService {

    private final PassportServiceClient passportServiceClient;
    private final OrderCenterClient orderCenterClient;
    private final PaymentServiceClient paymentServiceClient;

    public OrderService(PassportServiceClient passportServiceClient,
                        OrderCenterClient orderCenterClient,
                        PaymentServiceClient paymentServiceClient) {
        this.passportServiceClient = passportServiceClient;
        this.orderCenterClient = orderCenterClient;
        this.paymentServiceClient = paymentServiceClient;
    }

    public CartAddResult addToCart(String token, String skuId, int quantity) {
        String userId = passportServiceClient.verifyAndGetUserId(token);
        String cartId = orderCenterClient.addToCart(userId, skuId, quantity);
        return new CartAddResult(userId, cartId, skuId, quantity, "added");
    }

    public OrderSubmitResult submitOrder(String token, String cartId, String addressId) {
        String userId = passportServiceClient.verifyAndGetUserId(token);
        String orderId = orderCenterClient.createOrder(userId, cartId, addressId);
        return new OrderSubmitResult(orderId, userId, "CREATED", "order submitted by bff orchestration");
    }

    public CheckoutDisplay checkout(String token, String orderId) {
        String userId = passportServiceClient.verifyAndGetUserId(token);
        return orderCenterClient.buildCheckoutDisplay(userId, orderId);
    }

    public PayResult pay(String token, String orderId, String payChannel) {
        String userId = passportServiceClient.verifyAndGetUserId(token);
        return paymentServiceClient.createPayment(userId, orderId, payChannel);
    }
}
