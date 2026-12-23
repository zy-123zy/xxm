# xxm

一个使用 Java 17 和 Spring Boot 3.1.2 的 Web 示例项目，通过两个 HTTP 接口演示请求处理。

## 本地运行

安装 JDK 17 和 Maven，在包含 `pom.xml` 的项目根目录执行：

```sh
mvn spring-boot:run
```

服务默认监听 `8080` 端口。启动后可在浏览器打开以下地址：

| 请求 | 本地地址 | 响应正文 |
| --- | --- | --- |
| `GET /` | <http://localhost:8080/> | `Hello, Git!` |
| `GET /ping` | <http://localhost:8080/ping> | `pong-dev` |
