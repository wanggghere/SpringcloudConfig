# Spring Cloud Config Demo

这是一个最简单的 Spring Cloud Config 示例，包含：

- **config-server**：Spring Cloud Config Server，读取本仓库 `respo/` 目录下的配置文件
- **config-client**：Spring Boot 客户端，从 Config Server 拉取配置并通过 REST 接口暴露

## 项目结构

```
├── respo/                          # Git 配置仓库（Config Server 的数据源）
│   ├── config-client-dev.properties
│   ├── address-dev.properties
│   ├── user-dev.properties
│   └── zuul-dev.properties
├── config-server/                  # Config Server 模块（端口 8888）
└── config-client/                  # Config Client 模块（端口 8080）
```

## 快速启动

### 1. 编译项目

```bash
mvn clean package -DskipTests
```

### 2. 启动 Config Server（先启动）

```bash
cd config-server
mvn spring-boot:run
```

启动后可访问：
- `http://localhost:8888/config-client/dev` — 查看 config-client 的 dev 配置

### 3. 启动 Config Client

```bash
cd config-client
mvn spring-boot:run
```

启动后可访问：
- `http://localhost:8080/foo` — 返回 `foo` 配置值（来自 `respo/config-client-dev.properties`）
- `http://localhost:8080/message` — 返回 `democonfigclient.message` 配置值

## 工作原理

1. Config Server 以本地 Git 仓库（`respo/` 目录）作为配置数据源
2. Config Client 启动时通过 `spring.config.import=configserver:http://localhost:8888` 从 Config Server 拉取配置
3. 客户端应用名为 `config-client`、Profile 为 `dev`，对应读取 `respo/config-client-dev.properties`
