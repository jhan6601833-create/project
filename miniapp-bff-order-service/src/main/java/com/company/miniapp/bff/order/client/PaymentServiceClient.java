package com.company.miniapp.bff.order.client;

import com.company.miniapp.bff.order.model.PayResult;
import org.springframework.stereotype.Component;

@Component
public class PaymentServiceClient {

    public PayResult createPayment(String userId, String orderId, String payChannel) {
        // 示例：真实场景应调用支付服务获取支付单与拉起参数
        return new PayResult(
                orderId,
                "pay-" + userId + "-" + orderId,
                payChannel,
                "PAYING",
                "https://pay.example.com/cashier?orderId=" + orderId);
    }
}
