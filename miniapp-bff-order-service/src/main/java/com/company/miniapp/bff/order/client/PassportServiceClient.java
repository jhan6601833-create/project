package com.company.miniapp.bff.order.client;

import org.springframework.stereotype.Component;

@Component
public class PassportServiceClient {

    public String verifyAndGetUserId(String token) {
        // 示例：真实场景应调用 passport 服务完成鉴权与用户态解析
        return "user-" + token;
    }
}
