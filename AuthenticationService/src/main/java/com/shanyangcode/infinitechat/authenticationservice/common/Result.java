package com.shanyangcode.infinitechat.authenticationservice.common;
import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.http.HttpStatus;
// 接口响应体：
// 1.业务状态码code  2.错误消息msg  3.响应数据data


@Data
@Accessors(chain = true) // 开启链式编程
public class Result<T> {

    private int code; // 存储HTTP状态码或业务状态码（如：200-成功，400-客户端错误，500-服务器错误）
    private String message; // 存储操作结果的描述信息（如："成功"、"用户不存在"、"参数错误"等）
    private T data;// 存储实际的响应数据，类型为泛型 T，可以容纳任何类型的数据对象

    // 作用:创建一个表示成功操作的Result对象
    public static <T> Result<T> OK(T data) {   // Result<T>：返回类型，与当前类的泛型类型一致
        Result<T> r = new Result<>();

        return r.setCode(HttpStatus.OK.value()).setData(data);
    }

    public static <T> Result<T> DatabaseError(String msg) {         // 服务器内部错误 状态码：500
        Result<T> r = new Result<>();

        return r.setCode(HttpStatus.INTERNAL_SERVER_ERROR.value()).setMessage(msg);
    }
}