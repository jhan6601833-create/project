# miniapp-bff-platform

面向 C 端小程序业务的 BFF 平台脚手架，基于 **JDK 17 + Spring Boot 3**。

## 模块拆分

- `miniapp-bff-common`
  - 公共响应模型、全局异常处理等基础能力。
- `miniapp-bff-admin-service`
  - 后端管理侧 BFF（后台运营、配置管理等）。
- `miniapp-bff-customer-service`
  - C 端小程序 BFF（首页、用户中心等）。
- `miniapp-bff-order-service`
  - 下单相关 BFF（创建订单、订单查询等）。

## 技术基线

- Java: **17**
- Spring Boot: **3.2.5**
- Maven 多模块

## 快速启动

```bash
mvn -pl miniapp-bff-admin-service spring-boot:run
mvn -pl miniapp-bff-customer-service spring-boot:run
mvn -pl miniapp-bff-order-service spring-boot:run
```

## 预置接口

- 管理端：`GET /admin/dashboard`
- C 端：`GET /c/home`
- 下单：`POST /order/create?userId=u1&skuId=s1`

## 后续建议

1. 引入网关与统一鉴权（JWT / OAuth2）。
2. 补充领域模型与数据库持久化层。
3. 增加 OpenAPI 文档与接口契约测试。
4. 增加灰度发布与配置中心能力。
