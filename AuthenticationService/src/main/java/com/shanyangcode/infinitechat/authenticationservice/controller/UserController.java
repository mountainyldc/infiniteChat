package com.shanyangcode.infinitechat.authenticationservice.controller;

// 用户类路由

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

//作用：引入 Spring 提供的注解（Annotation）。
//@RestController：告诉 Spring 这是一个控制器类，并且返回的是 JSON 或字符串（REST 风格接口）。
//@GetMapping：告诉 Spring 这个方法对应 HTTP 的 GET 请求，即访问某个 URL 会触发这个方法。

@RestController                    // @RestController：这个类里的方法都会被 Spring 当作 REST API 来处理。
public class UserController {
    @GetMapping("/api/v1/hello")   // 当有人访问 http://localhost:8080/api/v1/hello 时，这个方法会被调用
    public String hello() {
        return "hi,I'm YLD!";

    }
}