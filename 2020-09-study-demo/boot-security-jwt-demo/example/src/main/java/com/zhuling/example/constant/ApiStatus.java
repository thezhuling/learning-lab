package com.zhuling.example.constant;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/17 18:28
 **/
public enum ApiStatus {
    OK(200, "请求成功"), // 业务请求成功统一编码
    FAIL(400, "请求失败"), // 业务请求失败统一编码
    UNAUTHORIZED(401, "非法访问"), // 请求非法统一编码
    NOT_PERMISSION(403, "无权访问"), // 权限不足统一编码
    NOT_FOUND(404, "请求资源不存在"), // 资源不存在统一编码
    ERROR(500, "服务器异常，请联系管理员"); // 业务服务异常统一编码

    private final int code;
    private final String message;

    ApiStatus(int code, String message) {
        this.code = code;
        this.message = message;
    }

    public int getCode() {
        return code;
    }

    public String getMessage() {
        return message;
    }
}
