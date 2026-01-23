# 每日打卡系统 - 搭建文档

## 项目简介

这是一个基于SpringBoot和Vue3的前后端分离的每日打卡系统，实现了用户注册、登录和每日打卡功能。

## 技术栈

### 后端
- Spring Boot 4.0.1
- Spring Security (JWT认证)
- Spring Data JPA
- MySQL
- JWT (JSON Web Token)

### 前端
- Vue 3
- Vue Router
- Pinia (状态管理)
- Element Plus (UI组件库)
- Axios (HTTP客户端)
- Vite (构建工具)

## 项目结构

```
firstsite/
├── firstsite/                          # 后端项目
│   ├── src/
│   │   ├── main/
│   │   │   ├── java/
│   │   │   │   └── com/site/firstsite/
│   │   │   │       ├── config/         # 配置类
│   │   │   │       │   ├── SecurityConfig.java
│   │   │   │       │   └── JwtAuthenticationFilter.java
│   │   │   │       ├── controller/     # 控制器
│   │   │   │       │   ├── AuthController.java
│   │   │   │       │   └── CheckInController.java
│   │   │   │       ├── dto/            # 数据传输对象
│   │   │   │       │   ├── ApiResponse.java
│   │   │   │       │   ├── LoginRequest.java
│   │   │   │       │   ├── LoginResponse.java
│   │   │   │       │   └── RegisterRequest.java
│   │   │   │       ├── entity/         # 实体类
│   │   │   │       │   ├── User.java
│   │   │   │       │   └── CheckIn.java
│   │   │   │       ├── repository/     # 数据访问层
│   │   │   │       │   ├── UserRepository.java
│   │   │   │       │   └── CheckInRepository.java
│   │   │   │       ├── service/        # 业务逻辑层
│   │   │   │       │   ├── UserService.java
│   │   │   │       │   └── CheckInService.java
│   │   │   │       ├── util/           # 工具类
│   │   │   │       │   └── JwtUtil.java
│   │   │   │       └── FirstsiteApplication.java
│   │   │   └── resources/
│   │   │       └── application.yaml    # 配置文件
│   │   └── test/
│   └── pom.xml                         # Maven依赖配置
│
└── frontend/                            # 前端项目
    ├── src/
    │   ├── views/                      # 页面组件
    │   │   ├── Login.vue
    │   │   ├── Register.vue
    │   │   ├── CheckIn.vue
    │   │   └── History.vue
    │   ├── stores/                     # 状态管理
    │   │   └── auth.js
    │   ├── router/                     # 路由配置
    │   │   └── index.js
    │   ├── utils/                      # 工具类
    │   │   └── api.js
    │   ├── App.vue
    │   └── main.js
    ├── index.html
    ├── vite.config.js
    └── package.json
```

## 环境要求

- JDK 21+
- Maven 3.6+
- Node.js 16+
- MySQL 8.0+
- IDE (推荐 IntelliJ IDEA / VS Code)

## 详细搭建步骤

### 第一步：数据库准备

1. 安装MySQL数据库（如果未安装）
2. 创建数据库：
```sql
CREATE DATABASE firstsite CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

3. 数据库表将由JPA自动创建（`ddl-auto: update`）

### 第二步：后端配置

1. **修改数据库配置**

   编辑 `firstsite/src/main/resources/application.yaml`：
```yaml
spring:
  datasource:
    url: jdbc:mysql://localhost:3306/firstsite?useUnicode=true&characterEncoding=utf8&useSSL=false&serverTimezone=Asia/Shanghai
    username: root        # 修改为你的MySQL用户名
    password: root        # 修改为你的MySQL密码
```

2. **安装依赖并启动后端**

   在 `firstsite` 目录下执行：
```bash
# Windows
mvnw.cmd clean install

# Linux/Mac
./mvnw clean install
```

3. **运行后端服务**

```bash
# Windows
mvnw.cmd spring-boot:run

# Linux/Mac
./mvnw spring-boot:run
```

   或者使用IDE直接运行 `FirstsiteApplication.java`

   后端服务将在 `http://localhost:8080` 启动

### 第三步：前端配置

1. **进入前端目录**

```bash
cd frontend
```

2. **安装依赖**

```bash
npm install
```

   如果npm速度慢，可以使用cnpm或yarn：
```bash
# 使用cnpm
npm install -g cnpm --registry=https://registry.npmmirror.com
cnpm install

# 或使用yarn
yarn install
```

3. **启动开发服务器**

```bash
npm run dev
```

   前端服务将在 `http://localhost:3000` 启动

### 第四步：访问系统

1. 打开浏览器访问：`http://localhost:3000`
2. 首次使用需要注册账号
3. 注册成功后自动登录，可以开始打卡

## API接口说明

### 认证接口

#### 1. 用户注册
- **URL**: `POST /api/auth/register`
- **请求体**:
```json
{
  "username": "testuser",
  "password": "123456",
  "email": "test@example.com"
}
```
- **响应**:
```json
{
  "code": 200,
  "message": "注册成功",
  "data": {
    "token": "eyJhbGciOiJIUzI1NiIsInR5cCI6IkpXVCJ9...",
    "username": "testuser",
    "userId": 1
  }
}
```

#### 2. 用户登录
- **URL**: `POST /api/auth/login`
- **请求体**:
```json
{
  "username": "testuser",
  "password": "123456"
}
```
- **响应**: 同注册接口

### 打卡接口

#### 3. 每日打卡
- **URL**: `POST /api/checkin`
- **Headers**: `Authorization: Bearer {token}`
- **请求参数**: `remark` (可选，字符串)
- **响应**:
```json
{
  "code": 200,
  "message": "打卡成功",
  "data": {
    "id": 1,
    "checkDate": "2024-01-15",
    "checkTime": "2024-01-15T10:30:00",
    "remark": "今天工作很充实"
  }
}
```

#### 4. 查询今日打卡状态
- **URL**: `GET /api/checkin/today`
- **Headers**: `Authorization: Bearer {token}`
- **响应**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": {
    "hasCheckedIn": true,
    "checkDate": "2024-01-15"
  }
}
```

#### 5. 查询打卡历史
- **URL**: `GET /api/checkin/list`
- **Headers**: `Authorization: Bearer {token}`
- **查询参数**:
  - `startDate` (可选): 开始日期，格式：YYYY-MM-DD
  - `endDate` (可选): 结束日期，格式：YYYY-MM-DD
- **响应**:
```json
{
  "code": 200,
  "message": "操作成功",
  "data": [
    {
      "id": 1,
      "checkDate": "2024-01-15",
      "checkTime": "2024-01-15T10:30:00",
      "remark": "今天工作很充实"
    }
  ]
}
```

## 功能特性

1. **用户认证**
   - 用户注册
   - 用户登录
   - JWT Token认证
   - 密码加密存储（BCrypt）

2. **打卡功能**
   - 每日打卡（防止重复打卡）
   - 打卡备注
   - 打卡历史查询
   - 按日期范围查询

3. **安全特性**
   - JWT Token认证
   - 密码BCrypt加密
   - CORS跨域支持
   - 请求拦截和验证

## 常见问题

### 1. 后端启动失败

**问题**: 数据库连接失败
- **解决**: 检查MySQL是否启动，数据库配置是否正确

**问题**: 端口被占用
- **解决**: 修改 `application.yaml` 中的 `server.port` 或关闭占用8080端口的程序

### 2. 前端启动失败

**问题**: npm install 失败
- **解决**: 清除缓存后重试：`npm cache clean --force`，或使用cnpm

**问题**: 端口被占用
- **解决**: 修改 `vite.config.js` 中的 `server.port`

### 3. 前后端无法通信

**问题**: CORS跨域错误
- **解决**: 检查后端CORS配置，确保允许前端域名

**问题**: 401未授权错误
- **解决**: 检查Token是否正确传递，Token是否过期

### 4. 数据库表未创建

**问题**: JPA未自动创建表
- **解决**: 检查 `application.yaml` 中 `ddl-auto: update` 配置，确保数据库连接正常

## 生产环境部署建议

1. **后端部署**
   - 使用 `mvn clean package` 打包
   - 运行 `java -jar target/firstsite-0.0.1-SNAPSHOT.jar`
   - 建议使用Nginx反向代理
   - 配置HTTPS

2. **前端部署**
   - 使用 `npm run build` 构建
   - 将 `dist` 目录部署到Nginx或静态服务器
   - 配置API代理

3. **数据库优化**
   - 修改 `ddl-auto` 为 `validate` 或 `none`
   - 配置数据库连接池
   - 添加数据库索引

4. **安全加固**
   - 修改JWT密钥为强随机字符串
   - 配置HTTPS
   - 添加请求频率限制
   - 配置日志记录

## 开发建议

1. **代码规范**
   - 遵循Java和Vue代码规范
   - 使用统一的代码格式化工具

2. **测试**
   - 编写单元测试
   - 进行接口测试

3. **版本控制**
   - 使用Git进行版本管理
   - 添加 `.gitignore` 文件

## 许可证

本项目仅供学习使用。

## 联系方式

如有问题，请提交Issue或联系开发者。



