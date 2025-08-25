package com.shanyangcode.infinitechat.authenticationservice.service;

import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import com.shanyangcode.infinitechat.authenticationservice.model.User;
import com.baomidou.mybatisplus.extension.service.IService;

/**
* @author 24231
* @description 针对表【user(用户表)】的数据库操作Service
* @createDate 2025-08-23 20:26:42
*/
public interface UserService extends IService<User> {

    RegisterResponse register(RegisterRequest registerRequest);         // 签名

}
