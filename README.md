# learning-lab

学习与练习代码合集，按「年月-主题」分目录，各子项目独立构建。
每个子目录的历史都保留，`git log -- <子目录>` 可追到原始提交，导入点见 `import/<原仓库>` tag。
公开前已清洗全部历史：配置里的数据库密码、邮箱授权码、服务器 IP、手机号、邮箱、域名和会话 ID 已替换为占位值（`changeme` / `127.0.0.1` / `13800000000` / `example@example.com` / `example.com` / 全 0），study-demo 移除了 IDE 配置和数据文件。

| 目录 | 内容 | 原仓库 |
|---|---|---|
| `2020-09-study-demo/` | SSM、Spring Security + JWT、Spring / MyBatis / Redis 练习、Vue demo、taobao 后台与自动化工具 | study-demo@master |
| `2021-01-spring-boot-vue-app/` | Spring Boot 2.4 + Vue 2 前后端小项目：JPA / Redis / 邮件通知 / RestTemplate 连接池 + vue-cli、axios（导入时的目录名是 `2021-01-spring-boot-vue/`，更早的历史用 `git log --follow` 或旧路径查） | app@main + app-ui@main |
| `2022-01-spring-cloud/` | Spring Cloud 多服务：gateway、hystrix、注册中心、company / order / person / product / sign 服务 | 2022-Jan@master |
| `2022-04-spring-cloud-alibaba/` | Spring Cloud Alibaba：config / provider / consumer | 2022-April@dev |
