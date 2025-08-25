package com.shanyangcode.infinitechat.authenticationservice.controller;

// 用户类路由

import com.shanyangcode.infinitechat.authenticationservice.common.Result;
import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

//作用：引入 Spring 提供的注解（Annotation）。
//@RestController：告诉 Spring 这是一个控制器类，并且返回的是 JSON 或字符串（REST 风格接口）。
//@GetMapping：告诉 Spring 这个方法对应 HTTP 的 GET 请求，即访问某个 URL 会触发这个方法。

@Slf4j                                // 日志
@RestController                    // @RestController：这个类里的方法都会被 Spring 当作 REST API 来处理。
@RequestMapping("/api/v1/user")
public class UserController {

    // 用户注册,请求数据POST,请求路径/api/v1/user/register,请求参数手机号、密码、验证码
    @PostMapping("/register")
    public Result<RegisterResponse> register(@RequestBody RegisterRequest request){
        RegisterResponse response = new RegisterResponse();

        return Result.OK(response);
    }
}