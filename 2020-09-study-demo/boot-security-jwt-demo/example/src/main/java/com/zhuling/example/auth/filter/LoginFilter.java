package com.zhuling.example.auth.filter;

import com.alibaba.fastjson.JSONObject;
import org.springframework.http.MediaType;
import org.springframework.security.authentication.AuthenticationServiceException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.nio.charset.StandardCharsets;

/**
 * @Project Example
 * @Author Juling
 * @Description 自定义登录校验逻辑
 * @Date 2020/8/3 20:58
 **/
public class LoginFilter extends UsernamePasswordAuthenticationFilter {
    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        if (!request.getMethod().equals("POST"))
            throw new AuthenticationServiceException("Authentication method not supported: " + request.getMethod());
        if (request.getContentType().equals(MediaType.APPLICATION_JSON_VALUE) || request.getContentType().equals("application/json;charset=UTF-8")) {
            JSONObject login_data = new JSONObject();
            try {
                login_data = JSONObject.parseObject(request.getInputStream(), StandardCharsets.UTF_8, JSONObject.class);
            } catch (IOException e) {
                e.printStackTrace();
            }
            String username = login_data.getString(getUsernameParameter());
            String password = login_data.getString(getPasswordParameter());

            if (username == null) username = "";

            if (password == null) password = "";

            username = username.trim();

            UsernamePasswordAuthenticationToken token = new UsernamePasswordAuthenticationToken(username, password);

            this.setDetails(request, token);

            return this.getAuthenticationManager().authenticate(token);

        } else {
            return super.attemptAuthentication(request, response);
        }
    }
}
