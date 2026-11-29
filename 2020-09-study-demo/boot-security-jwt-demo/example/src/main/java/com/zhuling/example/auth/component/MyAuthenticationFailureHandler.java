package com.zhuling.example.auth.component;

import com.alibaba.fastjson.JSON;
import com.zhuling.example.constant.ApiStatus;
import com.zhuling.example.model.ApiResult;
import org.springframework.security.authentication.*;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.AuthenticationFailureHandler;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/20 20:52
 **/
public class MyAuthenticationFailureHandler implements AuthenticationFailureHandler {
    @Override
    public void onAuthenticationFailure(HttpServletRequest httpServletRequest, HttpServletResponse response, AuthenticationException e) throws IOException, ServletException {
        ApiResult instance = ApiResult.instance(ApiStatus.FAIL);
        if (e instanceof LockedException) {
            instance.setMessage("账户被锁定，请联系管理员!");
        } else if (e instanceof CredentialsExpiredException) {
            instance.setMessage("密码过期，请联系管理员!");
        } else if (e instanceof AccountExpiredException) {
            instance.setMessage("账户过期，请联系管理员!");
        } else if (e instanceof DisabledException) {
            instance.setMessage("账户被禁用，请联系管理员!");
        } else if (e instanceof BadCredentialsException) {
            instance.setMessage("用户名或者密码输入错误，请重新输入!");
        } else {
            instance.setMessage(e.getMessage());
        }
        response.setHeader("Cache-Control", "no-cache");
        response.setCharacterEncoding("UTF-8");
        response.setContentType("application/json");
        response.setStatus(HttpServletResponse.SC_OK);
        response.getWriter().println(JSON.toJSONString(instance));
        response.getWriter().flush();
        response.getWriter().close();
    }
}
