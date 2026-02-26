package com.bjdj.enums;

import com.bjdj.commons.exception.ErrorCodeEnum;
import lombok.Getter;

@Getter
public enum BizErrorCodeEnum implements ErrorCodeEnum {
    /**
     * 订单不存在
     */
    ORDER_NOT_FOUND("ORDER_NOT_FOUND", "订单不存在"),
    /**
     * 库存不足
     */
    INSUFFICIENT_STOCK("INSUFFICIENT_STOCK", "stock.not.enough"),
    /**
     * 支付失败
     */
    PAYMENT_FAILED("PAYMENT_FAILED", "支付失败");

    private final String code;
    private final String message;

    BizErrorCodeEnum(String code, String message) {
        this.code = code;
        this.message = message;
    }
}
