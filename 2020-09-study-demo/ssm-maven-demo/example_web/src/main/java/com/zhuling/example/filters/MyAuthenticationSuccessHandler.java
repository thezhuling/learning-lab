package com.zhuling.example.filters;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.dao.UserDao;
import com.zhuling.example.service.UserService;
import com.zhuling.example.utils.JwtTokenUtil;
import com.zhuling.example.utils.ResponseUtil;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.AuthenticationSuccessHandler;
import org.springframework.stereotype.Component;

import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

import static com.zhuling.example.filters.JWTAuthenticationFilter.HEADER_STRING;

/**
 * 自定义AuthenticationSuccessHandler跟AuthenticationFailureHandler
 * 认证成功后者失败后，不进行重定向跳转，而是返回Json数据，这就需要自定义Handler。
 * 认证成功后做两件事，第一件是生成token，之后的请求不再需要用户名密码，每次验证token。第二件是把信息返回给前端
 */
@Component
public class MyAuthenticationSuccessHandler implements AuthenticationSuccessHandler {

    @Override
    public void onAuthenticationSuccess(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, Authentication authentication) throws IOException, ServletException {
        // 获取UserDetails
        UserDetails userDetails = (UserDetails) httpServletRequest.getAttribute("user_details");
        // 生成token
        JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();
        String token = jwtTokenUtil.generateToken(userDetails);

        // 设置跨域
        httpServletResponse.setHeader("Access-Control-Allow-Origin", "*");
        httpServletResponse.setHeader(HEADER_STRING, token);

        // 封装返回信息
        JSONObject response_info = new JSONObject();
        response_info.put("data", httpServletRequest.getAttribute("user_info"));
        response_info.put(HEADER_STRING, token);
        response_info.put("msg", "success");
        response_info.put("code", 1);

        // 返回前端Json
        try {
            ResponseUtil.makeJsonResponse(httpServletResponse, HttpStatus.OK.value(), response_info);
        } catch (Exception e) {
            e.printStackTrace();
        }
    }
}
