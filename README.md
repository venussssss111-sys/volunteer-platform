# 校园志愿者服务平台

校园志愿者服务平台（毕业设计），Spring Boot 3 + Vue3 + Element Plus + MySQL。

## 目录

| 目录 | 说明 |
|---|---|
| backend/ | Java 17 + Spring Boot 3.2 + MyBatis-Plus 3.5 + Spring Security + JWT + Redis + Knife4j |
| frontend/ | Vue3 + Vite 5 + Element Plus + Pinia + Vue Router 4 + Axios + ECharts |
| sql/schema.sql | 28 张表 DDL + 初始数据 |

## 启动

1. 建库：在 MySQL 执行 sql/schema.sql（库名 volunteer_platform）。
2. 后端：修改 backend/src/main/resources/application.yml 的 datasource 账号密码；在 backend 目录执行 mvn spring-boot:run（端口 8080，接口前缀 /api，文档 http://localhost:8080/doc.html）。
3. 前端：在 frontend 目录执行 npm install && npm run dev（端口 5173，代理 /api → 8080）。
4. 初始账号（首次启动 DataInitializer 自动创建）：admin / admin123（管理员）、organizer / 123456、volunteer / 123456。

## 当前进度（骨架阶段）

- 已完成：工程骨架、统一响应体、异常处理、JWT 鉴权、注册/登录/刷新、用户信息、活动列表/详情、28 张表 SQL。
- 待开发（核心链路）：认证、活动发布与审核、岗位、报名、打卡、时长核算、履历；第二批：评价/成果公示/积分商城/论坛/动态公告/统计。
