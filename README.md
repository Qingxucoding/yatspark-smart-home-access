# YatSpark 智能家居权限与设备共享

YatSpark 是一个面向合住场景的多用户设备权限原型。管理员可以按用户和设备配置权限，普通用户从各自的工作台查看可用权限。项目展示了从需求、交互原型到后端实现和多角色演示的过程。

## 我的贡献

- 梳理管理员与普通用户的职责、设备权限配置和日志查看场景，与组员共同编写软件设计书，协调设计文档和阶段进度。
- 确定整体界面风格，独立设计 21 个以上小程序界面，覆盖登录注册、分角色工作台、权限配置、设备控制和日志查看，并梳理各页面的跳转与反馈状态。
- 输出交互逻辑和组件规范，参与前后端对接，将角色可见范围、权限编辑规则和异常反馈落实到界面设计中。

![设置页、管理员工作台和普通用户工作台的设计对照](documents/image/软件设计书/dashboard.png)

## 查看设计与演示

| 材料 | 内容 |
| --- | --- |
| [UI 矢量原型](documents/YatSpark%20UI设计矢量图.pdf) | 页面布局、角色差异及交互路径 |
| [需求分析](documents/YatSpark%20需求分析书.md) · [初版设计](documents/YatSpark%20软件设计书.md) · [迭代设计](documents/YatSpark%20软件设计书%20v2.0.md) | 用户场景、权限与设备模型、界面及接口规范 |
| [一期验收记录](documents/YatSpark%20第一期迭代验收书.md) | 阶段交付以及后续联调的改进项 |
| [后端源码](backend/) | Java 17、Spring Boot、MyBatis、MySQL 和 JWT。归档包含用户、权限和模板相关接口及设备数据模型。 |

团队保留了三种用户视角的 12 段历史录屏。录屏可用来查看注册、登录、权限配置和日志查询的操作流程。仓库中的可构建源码为后端，前端交互可通过上方原型和下方录屏查看。

| 流程 | 用户 1 | 用户 2 | 用户 3 |
| --- | --- | --- | --- |
| 注册 | [U1](video/TestCase1-1-U1.mp4) | [U2](video/TestCase1-1-U2.mp4) | [U3](video/TestCase1-1-U3.mp4) |
| 登录与角色工作台 | [U1](video/TestCase1-2-U1.mp4) | [U2](video/TestCase1-2-U2.mp4) | [U3](video/TestCase1-2-U3.mp4) |
| 权限配置与查看 | [U1](video/TestCase23-U1.mp4) | [U2](video/TestCase23-U2.mp4) | [U3](video/TestCase23-U3.mp4) |
| 日志查看 | [U1](video/TestCase4-U1.mp4) | [U2](video/TestCase4-U2.mp4) | [U3](video/TestCase4-U3.mp4) |

## 后端配置

使用 JDK 17、Maven 和本地 MySQL。创建空的 `smart_home` 数据库，并在同一个 MySQL 会话中导入表结构。归档表之间存在循环外键引用，导入期间需在该会话临时关闭外键检查。

```sql
USE smart_home;
SET SESSION FOREIGN_KEY_CHECKS = 0;
SOURCE backend/src/main/resources/schema.sql
SET SESSION FOREIGN_KEY_CHECKS = 1;
```

`SOURCE` 路径以从仓库根目录打开 `mysql` 客户端为前提。配置 `YATSPARK_DB_USER`、`YATSPARK_DB_PASSWORD` 和 `YATSPARK_JWT_SECRET` 环境变量后，在 `backend/` 目录运行 `mvn spring-boot:run`。归档默认监听 8080 端口，适合本地查看后端原型。 [表结构](backend/src/main/resources/schema.sql) · [应用配置](backend/src/main/resources/application.yml)
