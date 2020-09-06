package com.zhuling.example.auth.service;

import com.zhuling.example.model.ApiResult;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/17 19:10
 **/
public interface AuthService {
    ApiResult logout() throws Exception;

    ApiResult refreshToken(String token);
}
