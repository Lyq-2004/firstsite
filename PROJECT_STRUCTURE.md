# 项目结构详细说明

## 后端项目结构 (firstsite/)

### 1. 配置层 (config/)

#### SecurityConfig.java
- **功能**: Spring Security配置
- **主要配置**:
  - 密码加密器（BCrypt）
  - CORS跨域配置
  - JWT过滤器集成
  - 安全规则（允许认证接口公开访问）

#### JwtAuthenticationFilter.java
- **功能**: JWT认证过滤器
- **作用**: 
  - 拦截所有请求
  - 从请求头提取JWT Token
  - 验证Token有效性
  - 设置Spring Security认证上下文

### 2. 控制器层 (controller/)

#### AuthController.java
- **功能**: 用户认证相关接口
- **接口**:
  - `POST /api/auth/register` - 用户注册
  - `POST /api/auth/login` - 用户登录

#### CheckInController.java
- **功能**: 打卡相关接口
- **接口**:
  - `POST /api/checkin` - 每日打卡
  - `GET /api/checkin/today` - 查询今日打卡状态
  - `GET /api/checkin/list` - 查询打卡历史

### 3. 数据传输对象 (dto/)

#### ApiResponse.java
- **功能**: 统一API响应格式
- **字段**: code, message, data

#### LoginRequest.java / RegisterRequest.java
- **功能**: 登录/注册请求参数
- **验证**: 使用Jakarta Validation进行参数校验

#### LoginResponse.java
- **功能**: 登录/注册响应数据
- **包含**: token, username, userId

### 4. 实体类 (entity/)

#### User.java
- **功能**: 用户实体
- **字段**:
  - id: 主键
  - username: 用户名（唯一）
  - password: 密码（加密存储）
  - email: 邮箱
  - createdAt: 创建时间

#### CheckIn.java
- **功能**: 打卡记录实体
- **字段**:
  - id: 主键
  - user: 关联用户（多对一）
  - checkDate: 打卡日期
  - checkTime: 打卡时间
  - remark: 备注
- **约束**: 同一用户同一天只能打卡一次（唯一约束）

### 5. 数据访问层 (repository/)

#### UserRepository.java
- **功能**: 用户数据访问接口
- **方法**:
  - `findByUsername()` - 根据用户名查找
  - `existsByUsername()` - 检查用户名是否存在

#### CheckInRepository.java
- **功能**: 打卡记录数据访问接口
- **方法**:
  - `findByUserAndCheckDate()` - 查询用户某天的打卡记录
  - `findByUserOrderByCheckDateDesc()` - 查询用户所有打卡记录
  - `findByUserAndDateRange()` - 按日期范围查询

### 6. 业务逻辑层 (service/)

#### UserService.java
- **功能**: 用户业务逻辑
- **方法**:
  - `register()` - 用户注册（密码加密）
  - `findByUsername()` - 查找用户
  - `validatePassword()` - 验证密码

#### CheckInService.java
- **功能**: 打卡业务逻辑
- **方法**:
  - `checkIn()` - 执行打卡（防止重复）
  - `hasCheckedInToday()` - 检查今日是否已打卡
  - `getUserCheckIns()` - 获取用户打卡记录
  - `getUserCheckInsByDateRange()` - 按日期范围获取打卡记录

### 7. 工具类 (util/)

#### JwtUtil.java
- **功能**: JWT Token工具类
- **方法**:
  - `generateToken()` - 生成Token
  - `extractUsername()` - 提取用户名
  - `extractUserId()` - 提取用户ID
  - `validateToken()` - 验证Token
  - `isTokenExpired()` - 检查Token是否过期

## 前端项目结构 (frontend/)

### 1. 页面组件 (src/views/)

#### Login.vue
- **功能**: 登录页面
- **特性**: 表单验证、错误提示、跳转注册

#### Register.vue
- **功能**: 注册页面
- **特性**: 表单验证、邮箱格式验证、跳转登录

#### CheckIn.vue
- **功能**: 打卡页面
- **特性**: 
  - 显示今日打卡状态
  - 打卡功能（防重复）
  - 打卡备注
  - 跳转历史记录

#### History.vue
- **功能**: 打卡历史页面
- **特性**:
  - 列表展示打卡记录
  - 日期范围筛选
  - 时间格式化显示

### 2. 状态管理 (src/stores/)

#### auth.js
- **功能**: 用户认证状态管理
- **状态**:
  - token: JWT Token
  - username: 用户名
  - userId: 用户ID
  - isAuthenticated: 是否已认证
- **方法**:
  - `setAuth()` - 设置认证信息
  - `logout()` - 退出登录

### 3. 路由配置 (src/router/)

#### index.js
- **功能**: Vue Router配置
- **路由**:
  - `/` - 重定向到 `/checkin`
  - `/login` - 登录页
  - `/register` - 注册页
  - `/checkin` - 打卡页（需认证）
  - `/history` - 历史记录页（需认证）
- **路由守卫**: 自动检查认证状态，未登录跳转到登录页

### 4. 工具类 (src/utils/)

#### api.js
- **功能**: Axios HTTP客户端配置
- **特性**:
  - 统一请求拦截（自动添加Token）
  - 统一响应拦截（错误处理）
  - Token过期自动跳转登录

### 5. 主文件

#### App.vue
- **功能**: 根组件
- **特性**: 
  - 顶部导航栏（登录后显示）
  - 用户信息显示
  - 退出登录功能

#### main.js
- **功能**: 应用入口
- **配置**: 
  - Vue应用初始化
  - 插件注册（Pinia, Router, Element Plus）
  - Element Plus图标注册

## 配置文件说明

### 后端配置 (application.yaml)

```yaml
spring:
  datasource:          # 数据库配置
    url: jdbc:mysql://...
    username: root
    password: root
  jpa:                 # JPA配置
    hibernate:
      ddl-auto: update # 自动更新表结构
    show-sql: true     # 显示SQL语句

jwt:                   # JWT配置
  secret: ...         # 密钥
  expiration: 86400000 # Token过期时间（24小时）

server:
  port: 8080          # 服务端口
```

### 前端配置 (vite.config.js)

```javascript
{
  server: {
    port: 3000,       # 开发服务器端口
    proxy: {          # API代理配置
      '/api': {
        target: 'http://localhost:8080'
      }
    }
  }
}
```

## 数据流说明

### 用户登录流程

1. 用户在前端输入用户名和密码
2. 前端发送 `POST /api/auth/login` 请求
3. 后端验证用户名和密码
4. 验证成功，生成JWT Token
5. 返回Token给前端
6. 前端存储Token到localStorage和Pinia
7. 后续请求自动在请求头携带Token

### 打卡流程

1. 用户点击打卡按钮
2. 前端从localStorage获取Token
3. 发送 `POST /api/checkin` 请求，Header携带Token
4. 后端JWT过滤器验证Token
5. 从Token中提取用户ID
6. 检查今日是否已打卡
7. 未打卡则创建打卡记录
8. 返回打卡结果给前端
9. 前端更新UI显示

## 安全机制

1. **密码加密**: 使用BCrypt加密存储
2. **JWT认证**: 无状态Token认证
3. **CORS配置**: 允许跨域请求
4. **路由守卫**: 前端路由自动检查认证状态
5. **请求拦截**: 自动添加Token到请求头
6. **响应拦截**: Token过期自动跳转登录

## 扩展建议

1. **添加角色权限**: 在User实体中添加role字段，实现RBAC
2. **添加验证码**: 登录和注册时添加图形验证码
3. **添加邮件通知**: 打卡成功后发送邮件通知
4. **添加统计功能**: 打卡天数统计、连续打卡天数等
5. **添加导出功能**: 导出打卡记录为Excel
6. **添加移动端适配**: 响应式设计优化移动端体验



