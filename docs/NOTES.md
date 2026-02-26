# 项目备注（Notes）

本文档用于记录项目协作中的约定、排查建议和后续演进方向，帮助新同学快速上手。

## 1. 模块职责边界（建议）

## 1.1 BFF 职责提醒（重要）

- 小程序 BFF 只做编排、聚合、字段适配，不承载核心交易能力。
- 下单核心流程由订单中心负责，BFF 仅作为编排入口。
- 登录态与身份校验由 passport 服务负责。
- 支付创建与支付结果以支付服务为准。

- `miniapp-bff-common`
  - 仅放跨模块共享能力（响应模型、异常、基础工具）。
  - 不放业务依赖（避免 common 反向耦合业务模块）。
- `miniapp-bff-*-service`
  - 每个模块对应一个业务域入口（admin/customer/order）。
  - 控制器保持轻量：参数校验 + 调用 service + 返回统一响应。

## 2. 接口与错误码约定（建议）

- 统一返回结构：优先使用 `ApiResponse<T>`。
- 业务异常：统一抛 `BffException`，由全局异常处理器转换成标准错误响应。
- 新增业务错误码时，建议在各业务模块内维护枚举并补充注释，避免魔法字符串。

## 3. 开发与调试建议

- 本地调试优先使用模块级启动（更快）：
  - `mvn -pl miniapp-bff-admin-service spring-boot:run`
  - `mvn -pl miniapp-bff-customer-service spring-boot:run`
  - `mvn -pl miniapp-bff-order-service spring-boot:run`
- 多模块协作时，先执行一次根目录构建以确保依赖一致：
  - `mvn clean install -DskipTests`

## 4. 日志与可观测性建议

- 每个请求建议携带 traceId（可接入 MDC/链路追踪方案）。
- 关键业务节点至少记录：请求入参摘要、外部调用结果、异常上下文。
- 注意日志脱敏：手机号、证件号、token 等敏感字段必须脱敏。

## 5. 后续可落地事项（TODO）

- [ ] 增加 OpenAPI/Swagger 文档自动生成。
- [ ] 增加统一鉴权与权限模型（如 JWT + 角色权限）。
- [ ] 接入配置中心与环境隔离能力。
- [ ] 补充集成测试与契约测试。
- [ ] 按业务域拆分错误码与监控告警指标。

## 6. 协作备注

- 变更公共模型（`miniapp-bff-common`）时，请同步检查所有业务模块编译与接口兼容性。
- PR 建议包含：
  - 变更背景
  - 影响范围
  - 回归验证结果
  - 回滚方案（如有）
