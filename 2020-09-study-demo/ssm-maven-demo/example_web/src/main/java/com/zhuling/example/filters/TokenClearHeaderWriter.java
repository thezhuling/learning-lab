package com.zhuling.example.filters;

import org.apache.commons.lang3.StringUtils;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.header.HeaderWriter;

import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

import static com.zhuling.example.filters.JWTAuthenticationFilter.HEADER_STRING;

/**
 * 注销时前端只发送给后端token，把token清除后就算是注销成功了。
 * 这里是回调方法，被xml中注册的LogoutFilter调用。时机是/logout被请求时。
 */
public class TokenClearHeaderWriter implements HeaderWriter {
    @Override
    public void writeHeaders(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse) {
        String token = httpServletRequest.getHeader(HEADER_STRING);

        // token清除
        if (StringUtils.isNotBlank(token)) {
            httpServletResponse.setHeader(HEADER_STRING, "");
        }

        // 真正的权限清除
        SecurityContextHolder.getContext().setAuthentication(null);
    }
}
