package com.zhuling.example.auth.component;

import com.alibaba.fastjson.JSON;
import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.auth.cache.Cache;
import com.zhuling.example.auth.cache.CacheName;
import com.zhuling.example.auth.model.AccessToken;
import com.zhuling.example.auth.model.UserDetail;
import com.zhuling.example.auth.provide.JwtProvider;
import com.zhuling.example.model.ApiResult;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.core.Authentication;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;

import javax.annotation.Resource;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @Project Example
 * @Author Juling
 * @Description 登录成功
 * @Date 2020/8/20 20:50
 **/
public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {
    @Autowired
    private Cache caffeineCache;

    @Resource
    private JwtProvider jwtProvider;

    @Override
    public void onAuthenticationSuccess(HttpServletRequest httpServletRequest, HttpServletResponse response, Authentication authentication) throws IOException, ServletException {
        UserDetail userDetail = (UserDetail) authentication.getPrincipal();
        AccessToken accessToken = jwtProvider.generateToken(userDetail);

        caffeineCache.put(CacheName.USER, userDetail.getUsername(), userDetail);// 放入缓存
        response.setHeader("authorization", accessToken.getToken());

        response.setHeader("Cache-Control", "no-cache");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");

        response.getWriter().println(JSON.toJSONString(ApiResult.ok(accessToken)));
        response.getWriter().flush();
        response.getWriter().close();
    }
}
