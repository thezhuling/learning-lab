# app（2021-01）

Spring Boot 2.4 + Vue 2 前后端分离小项目，两部分各自独立构建。

| 目录 | 内容 |
|---|---|
| `server/` | 后端：Spring Boot 2.4 / Gradle / war，JPA + MySQL、Redis（lettuce）、Spring Mail、RestTemplate 连接池、线程池；`zaizao` 模块是留言预约并发邮件通知 |
| `ui/` | 前端：Vue 2 + axios（vue-cli 4） |

原为私有仓库 thezhuling/app（后端）与 app-ui（前端），导入点见 tag `import/app`。
配置中的密码、服务器地址、邮箱等已替换为占位值，需要运行时自行填写 `server/src/main/resources/application.yml`。
