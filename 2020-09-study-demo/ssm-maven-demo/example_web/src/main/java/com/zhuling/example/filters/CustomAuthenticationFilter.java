package com.zhuling.example.filters;

import com.alibaba.fastjson.JSONObject;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.AuthenticationException;
import org.springframework.security.web.authentication.UsernamePasswordAuthenticationFilter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;
import java.io.InputStream;

/**
 * 创建继承UsernamePasswordAuthenticationFilter的自定义Login filter
 */
public class CustomAuthenticationFilter extends UsernamePasswordAuthenticationFilter {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Override
    public Authentication attemptAuthentication(HttpServletRequest request, HttpServletResponse response) throws AuthenticationException {
        ObjectMapper mapper = new ObjectMapper();
        UsernamePasswordAuthenticationToken token;
        InputStream is = null;
        try {
            is = request.getInputStream();
            // 反序列化读取user_name password
            JSONObject user = mapper.readValue(is, JSONObject.class);
            // 生成Token
            token = new UsernamePasswordAuthenticationToken(user.getString("user_name"), user.getString("password"));
        } catch (IOException e) {
            logger.error(e);
            throw new BadCredentialsException(e.getMessage());
        } finally {
            if (is != null) {
                try {
                    is.close();
                } catch (IOException e) {
                    e.printStackTrace();
                }
            }
        }

        setDetails(request, token);

        return this.getAuthenticationManager().authenticate(token);
    }
}
