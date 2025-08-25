package com.shanyangcode.infinitechat.authenticationservice.service.impl;

import com.baomidou.mybatisplus.core.conditions.query.QueryWrapper;
import com.baomidou.mybatisplus.extension.service.impl.ServiceImpl;
import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterRequest;
import com.shanyangcode.infinitechat.authenticationservice.data.user.register.RegisterResponse;
import com.shanyangcode.infinitechat.authenticationservice.model.User;
import com.shanyangcode.infinitechat.authenticationservice.service.UserService;
import com.shanyangcode.infinitechat.authenticationservice.mapper.UserMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.redis.core.StringRedisTemplate;
import org.springframework.stereotype.Service;

/**
* @author 24231
* @description 针对表【user(用户表)】的数据库操作Service实现
* @createDate 2025-08-23 20:26:42
*/

/*
这段代码是 Spring Boot 项目中一个用户服务层的实现类，
具体负责处理用户注册的核心业务逻辑。
它接收一个注册请求，检查用户是否已存在，
并（根据代码注释）计划通过验证 Redis 中存储的验证码来完成注册流程。
 */

@Service //标明这个类是一个“服务层”的 Bean,是控制器（Controller）和数据访问层（Mapper/Dao）之间的桥梁
public class UserServiceImpl extends ServiceImpl<UserMapper, User> implements UserService{

    /*
    extends ServiceImpl<UserMapper, User>这个类继承了 MyBatis-Plus 框架提供的通用服务实现类 ServiceImpl。
    通过继承它，UserServiceImpl 就自动获得了几乎所有常见的数据库操作（CRUD）方法，
    如 save, remove, update, get, list, count 等，
    无需自己再写实现。UserMapper 是操作数据库的接口，User 是数据库表对应的实体类。

    implements UserService: 这表示这个类实现了 UserService 接口。
    UserService 接口中定义了服务层需要对外提供的方法（如这里的 register 方法），
    而这个类就是这些方法的具体实现。这是一种良好的编程实践，将接口与实现分离，便于维护和测试。
     */

    @Autowired
    private StringRedisTemplate redisTemplate;

    /*
    进行了依赖注入.Spring 会自动将一个操作 Redis 的工具类StringRedisTemplate的实例赋值给 redisTemplate 变量。
    这使得可以在类中方便地使用 redisTemplate 来读取、写入 Redis 中的数据。
     */

    @Override
    public RegisterResponse register(RegisterRequest registerRequest) { //功能: 这是用户注册流程的入口方法

        String phone = registerRequest.getPhone();

        boolean register = isRegister(phone);

        //从请求对象中取出手机号。
        //调用私有的 isRegister 方法，传入手机号，检查该手机号是否已经被注册

        redisTemplate.opsForValue().get(phone);


        // 去查redis code == redisCode  相等就存数据库 不相等就报错


    }

    private boolean isRegister(String phone){
        QueryWrapper<User> queryWrapper =  new QueryWrapper<User>(); // 使用了 MyBatis-Plus 的QueryWrapper来构建数据库查询条件。
        queryWrapper.eq("phone", phone); // 构建查询条件：WHERE phone = #{phone}

        long count = this.count(queryWrapper);   // 执行查询，统计数量

        return count > 0; // true
    }

}




