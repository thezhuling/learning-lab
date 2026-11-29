package com.zhuling.example.filters;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.utils.ResponseUtil;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.http.HttpStatus;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * AuthenticationFailureHandler
 * 认证失败比较简单，直接返回403。
 */
@Component
public class MyAuthenticationFailureHandler implements AuthenticationFailureHandler {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Override
    public void onAuthenticationFailure(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, AuthenticationException e) throws IOException, ServletException {
        if (e instanceof BadCredentialsException) logger.warn("loginFailure");

        JSONObject response_info = new JSONObject();
        response_info.put("msg", e.getMessage());
        response_info.put("code", 1);
        ResponseUtil.makeJsonResponse(httpServletResponse, HttpStatus.OK.value(), response_info);
    }
}
