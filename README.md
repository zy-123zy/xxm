# xxm

一个使用 Java 17 和 Spring Boot 3.1.2 的 Web 示例项目，通过两个 HTTP 接口演示请求处理，并用 `/ping` 的返回值练习 Git 合并冲突。

## 启动前

当前版本的 [XxmApplication.java](src/main/java/com/example/xxm/XxmApplication.java) 在 `ping()` 方法里保留了 Git 冲突标记，直接编译会报错。运行前需在 `pong-dev` 和 `pong-demo` 中选一个返回值，保留对应的 `return` 语句，并删除另一条语句和三行冲突标记（`<<<<<<<`、`=======`、`>>>>>>>`）。

## 本地运行

安装 JDK 17 和 Maven，在包含 `pom.xml` 的项目根目录执行：

```sh
mvn spring-boot:run
```

服务默认监听 `8080` 端口。启动后可在浏览器打开以下地址：

| 请求 | 本地地址 | 响应正文 |
| --- | --- | --- |
| `GET /` | <http://localhost:8080/> | `Hello, Git!` |
| `GET /ping` | <http://localhost:8080/ping> | 解决冲突时保留的字符串 |
