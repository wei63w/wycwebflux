# wycwebflux

基于 Spring WebFlux 的响应式 RESTful API 项目。

## 技术栈

- **Java 21**
- **Spring Boot 4.0.6**
- **Spring WebFlux** - 响应式 Web 框架
- **Spring Data R2DBC** - 响应式数据库访问
- **PostgreSQL** - 数据库
- **SpringDoc OpenAPI** - API 文档 (Swagger UI)
- **Lombok** - 简化代码

## 功能特性

- 响应式编程模型 (Reactor)
- 非阻塞 I/O
- RESTful API 设计
- 统一异常处理
- 统一返回结果封装

## 项目结构

```
src/main/java/com/wyc/wycwebflux/
├── common/                 # 通用模块
│   ├── BizException.java   # 业务异常
│   ├── GlobalExceptionHandler.java  # 全局异常处理
│   └── Result.java         # 统一返回结果
├── config/                 # 配置模块
│   └── UserRouter.java     # 路由配置
├── controller/             # 控制器
│   └── UserController.java
├── entity/                 # 实体类
│   └── User.java
├── handler/                # 处理器
│   └── UserHandler.java
├── repository/             # 数据访问层
│   └── UserRepository.java
├── service/                # 服务层
│   ├── UserService.java
│   └── impl/UserServiceImpl.java
└── WycwebfluxApplication.java  # 启动类
```

## 快速开始

### 环境要求

- JDK 21+
- PostgreSQL 数据库
- Maven 3.6+

### 数据库配置

1. 创建数据库:
```sql
CREATE DATABASE webflux_db;
```

2. 创建用户表:
```sql
CREATE TABLE t_user (
    id SERIAL PRIMARY KEY,
    username VARCHAR(50),
    age INTEGER,
    email VARCHAR(100)
);
```

3. 修改 `src/main/resources/application.yaml` 中的数据库连接信息。

### 运行项目

```bash
# 编译项目
./mvnw clean package

# 运行项目
./mvnw spring-boot:run
```

### 访问 API 文档

启动项目后访问: http://localhost:8080/swagger-ui.html

## API 接口

| 方法 | 路径 | 描述 |
|------|------|------|
| GET | /users | 获取所有用户 |
| GET | /users/{id} | 根据 ID 获取用户 |
| POST | /users | 创建用户 |
| PUT | /users/{id} | 更新用户 |
| DELETE | /users/{id} | 删除用户 |

## License

MIT