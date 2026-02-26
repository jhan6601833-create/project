package com.company.miniapp.bff.order.client;

import com.company.miniapp.bff.order.model.CheckoutDisplay;
import java.math.BigDecimal;
import org.springframework.stereotype.Component;

@Component
public class OrderCenterClient {

    public String addToCart(String userId, String skuId, int quantity) {
        // 示例：真实场景应调用订单中心/购物车服务
        return "cart-" + userId + "-" + skuId + "-" + quantity;
    }

    public String createOrder(String userId, String cartId, String addressId) {
        // 示例：真实场景应调用订单中心创建订单
        return "order-" + userId + "-" + cartId + "-" + addressId;
    }

    public CheckoutDisplay buildCheckoutDisplay(String userId, String orderId) {
        // 示例：真实场景应拉取订单中心金额、优惠、运费等信息并聚合展示
        return new CheckoutDisplay(orderId, userId, new BigDecimal("88.60"), "CNY", "小程序订单收银台", "WAIT_PAY");
    }
}
