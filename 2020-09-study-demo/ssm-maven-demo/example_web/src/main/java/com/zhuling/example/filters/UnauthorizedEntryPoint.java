package com.zhuling.example.filters;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.utils.ResponseUtil;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.AuthenticationEntryPoint;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 匿名访问时候，默认情况下登陆失败会跳转页面，这里就简单的返回401。
 */
@Component("loginEntryPoint")
public class UnauthorizedEntryPoint implements AuthenticationEntryPoint {
    @Override
    public void commence(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AuthenticationException e) throws IOException, ServletException {
        // 401を返す
        ResponseUtil.makeJsonResponse(httpServletResponse, HttpStatus.UNAUTHORIZED.value(), new JSONObject().put("message", e.getMessage()));
    }
}
