# java1234会议室预约管理系统

基于 Spring Boot 4 + Vue 3 + Element Plus + MySQL 8 的前后端分离会议室预约管理系统。

## 项目结构

```
selftry/
├── sever/          # Spring Boot 4 后端
│   ├── src/main/java/com/clawedpen/
│   │   ├── config/         # 配置类（Security、CORS、文件上传）
│   │   ├── controller/     # REST 接口控制器
│   │   ├── entity/         # 数据库实体类
│   │   ├── dto/            # 数据传输对象
│   │   ├── mapper/         # MyBatis 映射接口
│   │   ├── service/        # 业务接口
│   │   ├── service/impl/   # 业务实现
│   │   └── common/         # 通用工具类
│   └── src/main/resources/
│       ├── application.yml # 应用配置
│       └── mapper/         # MyBatis XML 映射文件
├── client/         # Vue 3 + Element Plus 前端
│   └── src/
│       ├── router/         # 路由配置
│       ├── views/          # 页面组件
│       ├── api/            # 接口封装
│       └── style.css       # 全局样式
└── sql/
    └── init.sql            # 数据库初始化脚本（建表+测试数据）
```

## 技术栈

| 层级 | 技术 | 版本 |
|------|------|------|
| 后端框架 | Spring Boot | 4.0.6 |
| 数据库访问 | MyBatis | 4.0.1 |
| 数据库 | MySQL | 8.0 |
| 安全框架 | Spring Security | 6.x |
| 前端框架 | Vue | 3.5 |
| UI 组件库 | Element Plus | 2.8 |
| 图表 | ECharts | 5.5 |
| 路由 | Vue Router | 4.4 |
| HTTP 请求 | Axios | 1.7 |
| 构建工具 | Vite | 8.0 |

## 功能模块

### 管理员功能
- 系统首页：数据统计大屏（会议室总数、用户总数、今日预约数、待审核数；饼图+柱状图可视化）
- 会议室管理：增删改查会议室，上传会议室图片
- 用户管理：查看所有用户，修改角色，重置密码
- 预约审核：查看所有预约记录，通过/驳回预约，填写审核意见
- 公告管理：发布和管理系统公告

### 普通用户功能
- 系统首页：查看统计数据和大屏图表
- 预约会议室：选择会议室，填写会议标题和时间段，提交预约
- 我的预约：查看自己的预约记录，可取消待审核的预约

## 快速启动

### 环境要求
- JDK 17+
- MySQL 8.0
- Node.js 18+
- Maven 3.8+

### 1. 初始化数据库
执行 `sql/init.sql` 脚本，创建数据库和表，插入测试数据。

### 2. 启动后端
```bash
cd sever
mvn spring-boot:run
```
后端默认运行在 `http://localhost:8080`

### 3. 启动前端
```bash
cd client
npm install
npm run dev
```
前端默认运行在 `http://localhost:3000`

### 4. 访问系统
打开浏览器访问 `http://localhost:3000`

### 测试账号

| 角色 | 用户名 | 密码 |
|------|--------|------|
| 管理员 | admin | 123456 |
| 普通用户 | zhangsan | 123456 |
| 普通用户 | lisi | 123456 |

所有测试用户密码均为 `123456`。

## 配置说明

### 后端配置 (`sever/src/main/resources/application.yml`)
- 数据库连接：需根据本地 MySQL 配置修改 `username` 和 `password`
- 文件上传：图片上传至 `D:/uploads/`，建议先手动创建该目录

### 前端配置 (`client/vite.config.js`)
- 开发环境下通过 Vite 代理转发 API 请求到后端 8080 端口
- 如有需要可修改代理目标地址

## 注意事项
- 密码采用明文存储（毕业设计要求），生产环境建议加密
- 文件上传目录 `D:/uploads/` 需提前创建
- 前端请求通过 Vite 代理转发，生产部署时需配置 Nginx 反向代理