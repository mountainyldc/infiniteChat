package com.shanyangcode.infinitechat.authenticationservice.data.user.register;

import lombok.Data;

// 请求
@Data                                  // 省掉getset方法
public class RegisterRequest {

    private String phone;

    private String password;

    private String code;
}
