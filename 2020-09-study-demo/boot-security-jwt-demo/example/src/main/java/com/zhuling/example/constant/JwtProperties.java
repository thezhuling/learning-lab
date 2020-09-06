package com.zhuling.example.constant;

import lombok.extern.slf4j.Slf4j;

/**
 * @Project Example
 * @Author Juling
 * @Description JWT配置
 * @Date 2020/8/17 17:06
 **/
@Slf4j
public class JwtProperties {
    /**
     * 密匙
     */
    public static final String apiSecretKey = "JWT_SECRET_KEY";

    /**
     * 过期时间-默认半个小时
     */
    public static final Long expirationTime = 1800L;

    /**
     * 默认存放token的请求头
     */
    public static final String requestHeader = "Authorization";

    /**
     * 默认token前缀
     */
    public static final String tokenPrefix = "Bearer";
}
