# miniapp-bff-platform

面向 C 端小程序业务的 BFF 平台脚手架，基于 **JDK 17 + Spring Boot 3**，用于快速搭建按业务域拆分的后端聚合服务。

## 1. 项目结构

- `miniapp-bff-common`
  - 公共响应模型、全局异常处理等基础能力。
- `miniapp-bff-admin-service`
  - 后端管理侧 BFF（后台运营、配置管理等）。
- `miniapp-bff-customer-service`
  - C 端小程序 BFF（首页、用户中心等）。
- `miniapp-bff-order-service`
  - 下单相关 BFF（创建订单、订单查询等）。

## 2. 技术基线

- Java: **17**
- Spring Boot: **3.2.5**
- Maven: 多模块聚合构建

## 3. 快速开始

### 3.1 环境要求

- JDK 17+
- Maven 3.8+

### 3.2 构建项目

```bash
mvn clean install -DskipTests
```

### 3.3 启动服务（按模块）

```bash
mvn -pl miniapp-bff-admin-service spring-boot:run
mvn -pl miniapp-bff-customer-service spring-boot:run
mvn -pl miniapp-bff-order-service spring-boot:run
```

## 4. 预置接口

- 管理端：`GET /admin/dashboard`
- C 端：`GET /c/home`
- 购物车加购：`POST /order/cart/add?token=t1&skuId=s1&quantity=1`
- 订单提交：`POST /order/submit?token=t1&cartId=c1&addressId=a1`
- 收银台展示：`GET /order/checkout?token=t1&orderId=o1`
- 支付拉起：`POST /order/pay?token=t1&orderId=o1&payChannel=WECHAT_PAY`

## 5. 开发约定（简要）

- 接口统一返回 `ApiResponse<T>`。
- 业务异常优先抛出 `BffException`，由全局异常处理。
- `common` 模块仅放共享基础能力，避免业务耦合。

更多协作备注与 TODO，请参考：[`docs/NOTES.md`](docs/NOTES.md)


## 6. BFF 边界说明

- 小程序 BFF 仅负责业务编排与聚合，不承载核心交易能力。
- 登录/用户态校验：由 `passport` 服务负责。
- 核心下单：由订单中心负责。
- 支付下单与支付状态：由支付服务负责。

## 7. 后续建议

1. 引入网关与统一鉴权（JWT / OAuth2）。
2. 补充领域模型与数据库持久化层。
3. 增加 OpenAPI 文档与接口契约测试。
4. 增加灰度发布与配置中心能力。
