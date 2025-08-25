package com.shanyangcode.infinitechat.authenticationservice.data.user.register;


import lombok.Data;
import lombok.experimental.Accessors;

// 响应
@Data
@Accessors(chain = true)         // 链式编程
public class RegisterResponse {

    private String phone;



}
