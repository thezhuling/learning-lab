package com.zhuling.example.auth.service.imp;

import com.zhuling.example.auth.cache.Cache;
import com.zhuling.example.auth.cache.CacheName;
import com.zhuling.example.auth.model.AccessToken;
import com.zhuling.example.auth.model.UserDetail;
import com.zhuling.example.auth.provide.AuthProvider;
import com.zhuling.example.auth.provide.JwtProvider;
import com.zhuling.example.auth.service.AuthService;
import com.zhuling.example.model.ApiResult;
import lombok.extern.log4j.Log4j2;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/17 19:11
 **/
@Service
@Log4j2
public class AuthServiceImpl implements AuthService {
    @Resource
    private JwtProvider jwtProvider;

    @Resource
    private Cache caffeineCache;


    @Override
    public ApiResult logout() throws Exception {
        caffeineCache.remove(CacheName.USER, AuthProvider.getLoginAccount());
        SecurityContextHolder.clearContext();
        return ApiResult.ok();
    }

    @Override
    public ApiResult refreshToken(String token) {
        AccessToken accessToken = jwtProvider.refreshToken(token);
        UserDetail userDetail = caffeineCache.get(CacheName.USER, accessToken.getLoginAccount(), UserDetail.class);
        caffeineCache.put(CacheName.USER, accessToken.getLoginAccount(), userDetail);
        return ApiResult.ok(accessToken);
    }
}
