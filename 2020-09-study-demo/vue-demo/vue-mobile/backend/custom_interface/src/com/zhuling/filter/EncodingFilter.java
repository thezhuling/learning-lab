package com.zhuling.filter;

import javax.servlet.*;
import javax.servlet.http.HttpServletRequest;
import java.io.IOException;

/**
 * @program: bookstore
 * @description: 通用解决get和post乱码过滤器
 * @author: Zhuling
 * @create: 2019-05-30 12:06
 */
public class EncodingFilter implements Filter {
    @Override
    public void init(FilterConfig filterConfig) throws ServletException {

    }

    @Override
    public void doFilter(ServletRequest servletRequest, ServletResponse servletResponse, FilterChain filterChain) throws IOException, ServletException {
        HttpServletRequest httpServletRequest = (HttpServletRequest) servletRequest;
        HttpServletRequest myRequest = new MyRequest(httpServletRequest);
        // 处理响应乱码
//        servletResponse.setContentType("text/html;charset=utf-8");
        filterChain.doFilter(myRequest, servletResponse);
    }

    @Override
    public void destroy() {

    }
}
