# Spring Boot 3.x Demo

这是一个基于 Spring Boot 3.5.7 和 Dubbo 3.3.6 的微服务示例项目，展示了现代 Java 微服务架构的最佳实践。

## 项目简介

本项目是一个多模块 Maven 项目，演示了以下技术栈的集成和使用：

- **Spring Boot 3.5.7** - 最新的 Spring Boot 框架
- **Apache Dubbo 3.3.6** - 高性能 RPC 框架，使用 Triple 协议
- **Nacos** - 服务注册与配置中心
- **MyBatis Plus** - 增强的 ORM 框架
- **MySQL** - 关系型数据库
- **Redis** - 缓存和分布式会话
- **Kafka** - 消息队列
- **RabbitMQ** - 消息队列
- **Java 17/21** - LTS 版本

## 项目结构

```
spring-boot-3x-demo/
├── demo-facade/          # API 接口定义模块
│   └── src/main/java/com/company/
│       ├── dto/          # 数据传输对象
│       │   ├── req/      # 请求 DTO
│       │   └── res/      # 响应 DTO
│       └── facade/       # Dubbo 服务接口
├── demo-service/         # 服务实现模块
│   └── src/main/java/com/company/
│       ├── Application.java    # 应用启动类
│       ├── config/            # 配置类
│       ├── controller/        # REST 控制器
│       ├── entity/            # 数据库实体
│       ├── facade/            # Dubbo 服务实现
│       ├── mapper/            # MyBatis Mapper
│       ├── service/           # 业务逻辑层
│       └── utils/             # 工具类
└── pom.xml               # 父 POM 文件
```

## 技术特性

### 1. 模块化设计
- **demo-facade**: 定义服务接口和 DTO，作为服务消费者的依赖
- **demo-service**: 服务提供者，实现业务逻辑和 Dubbo 服务

### 2. Dubbo 配置
- 使用 **Triple 协议**（Dubbo 3 推荐协议，支持 gRPC 互通）
- 集成 **Nacos** 作为注册中心
- 支持服务预热和优雅启动
- 配置了饥饿加载，避免首次请求超时

### 3. 数据持久化
- 使用 **MyBatis Plus** 简化 CRUD 操作
- 集成 **MySQL** 作为主数据库
- 支持驼峰命名自动转换

### 4. 分布式能力
- **Redis** 缓存支持
- **Kafka** 消息队列
- **RabbitMQ** 消息队列

## 快速开始

### 环境要求

- JDK 17+
- Maven 3.6+
- Docker（用于容器化部署）
- MySQL 8.0+
- Redis
- Nacos Server

### 本地开发

1. **克隆项目**
```bash
git clone <repository-url>
cd spring-boot-3x-demo
```

2. **配置数据库和中间件**

编辑 `demo-service/src/main/resources/application-local.yaml`，配置：
- MySQL 数据库连接
- Redis 连接信息
- Nacos 注册中心地址
- RabbitMQ/Kafka 连接（如需使用）

3. **编译项目**
```bash
mvn clean install
```

4. **运行服务**
```bash
cd demo-service
mvn spring-boot:run
```

5. **测试接口**
```bash
curl http://localhost:8081/test
```

## Docker 部署

### 1. 构建镜像

```bash
# 编译项目
mvn clean package -DskipTests

# 构建 Docker 镜像
docker build -t spring-boot-3x-demo:latest .
```

### 2. 运行容器

```bash
docker run -d \
  --name demo-service \
  -p 8080:8080 \
  -e SPRING_PROFILES_ACTIVE=local \
  -e JAVA_OPTS="-Xms512m -Xmx1024m" \
  spring-boot-3x-demo:latest
```

### 3. 查看日志

```bash
docker logs -f demo-service
```

## 配置说明

### application.yaml
主配置文件，定义活动的 profile：
```yaml
spring:
  profiles:
    active: local
```

### application-local.yaml
本地环境配置，包含：
- 服务端口：8081
- 数据库连接
- Redis 配置
- Dubbo 配置
- Nacos 注册中心

### Dubbo 配置要点

```yaml
dubbo:
  protocol:
    name: tri              # Triple 协议
    port: 50052
    serialization: protobuf
  registry:
    address: nacos://xxx   # Nacos 地址
  consumer:
    lazy: false            # 关闭懒加载
    init: true             # 饥饿加载，提前初始化
```

## API 示例

### REST API
- **GET** `/test` - 测试接口

### Dubbo 服务
```java
public interface TestServiceAFacade {
    TestRes methodTest(TestReq param);
    String methodTest2(String param);
}
```

## 开发指南

### 添加新的 Dubbo 服务

1. 在 `demo-facade` 模块定义接口和 DTO
2. 在 `demo-service` 模块实现接口
3. 使用 `@DubboService` 注解暴露服务
4. 配置相应的 group 和 version

### 添加新的 REST 接口

1. 在 `demo-service/controller` 包下创建 Controller
2. 使用 `@RestController` 注解
3. 定义请求映射和业务逻辑

## 常见问题

### 1. Dubbo 无法创建 .dubbo 目录
确保容器有足够的权限，或挂载外部卷：
```bash
docker run -v dubbo-data:/home/appuser/.dubbo ...
```

### 2. 服务启动后首次调用超时
配置文件中已设置 `lazy: false` 和 `init: true` 解决此问题

### 3. Nacos 注册失败
检查 Nacos 地址是否正确，网络是否可达

## 版本信息

- **Spring Boot**: 3.5.7
- **Dubbo**: 3.3.6
- **MyBatis Plus**: 3.5.12
- **Java**: 17/21

