package com.example.xxm;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class XxmApplication {
    public static void main(String[] args) {
        SpringApplication.run(XxmApplication.class, args);
    }

    @GetMapping("/")
    public String hello() {
        return "Hello, Git!";
    }

    @GetMapping("/ping")
    public String ping() {
<<<<<<< HEAD
        return "pong-dev";
=======
        return "pong-demo";
>>>>>>> ping-conflict-demo
    }
}
