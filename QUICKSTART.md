# 快速启动指南

## 5分钟快速启动

### 前置条件检查
- [ ] MySQL已安装并运行
- [ ] JDK 21已安装
- [ ] Node.js 16+已安装
- [ ] Maven已安装（或使用项目自带的mvnw）

### 步骤1：创建数据库（1分钟）

打开MySQL命令行或客户端，执行：
```sql
CREATE DATABASE firstsite CHARACTER SET utf8mb4 COLLATE utf8mb4_unicode_ci;
```

### 步骤2：配置数据库连接（1分钟）

编辑 `firstsite/src/main/resources/application.yaml`，修改数据库用户名和密码：
```yaml
spring:
  datasource:
    username: root        # 改为你的MySQL用户名
    password: root        # 改为你的MySQL密码
```

### 步骤3：启动后端（2分钟）

在 `firstsite` 目录下执行：

**Windows:**
```cmd
mvnw.cmd spring-boot:run
```

**Linux/Mac:**
```bash
./mvnw spring-boot:run
```

等待看到 "Started FirstsiteApplication" 表示启动成功。

### 步骤4：启动前端（1分钟）

打开新的终端窗口，在 `frontend` 目录下执行：
```bash
cd frontend
npm install
npm run dev
```

### 步骤5：访问系统

打开浏览器访问：`http://localhost:3000`

## 常见启动问题

### 后端启动失败

**错误**: `java.sql.SQLException: Access denied for user`
- **解决**: 检查数据库用户名和密码是否正确

**错误**: `Port 8080 is already in use`
- **解决**: 关闭占用8080端口的程序，或修改 `application.yaml` 中的端口

### 前端启动失败

**错误**: `npm ERR! code ENOENT`
- **解决**: 确保在 `frontend` 目录下执行命令

**错误**: `Port 3000 is already in use`
- **解决**: 修改 `vite.config.js` 中的端口号

## 测试账号

首次使用需要注册账号，注册后即可使用。

## 下一步

- 查看完整文档：`README.md`
- 了解API接口：查看 `README.md` 中的API接口说明
- 自定义配置：修改 `application.yaml` 和前端配置



