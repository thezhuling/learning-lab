package com.zhuling.example.filters;

import com.zhuling.example.service.UserService;
import com.zhuling.example.utils.JwtTokenUtil;
import org.apache.commons.lang3.StringUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * 自定义OncePerRequestFilter
 * 搞定了Login认证后，接下来要解决的事情是登陆成功之后的请求都是通过token验证，
 * 而不再发送用户名跟密码，验证token信息是否正确是否过期的则是自定义的OncePerRequestFilter。
 */
@Component("jwtFilter")
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    //     token header（这个是你跟前端商量好的请求头，不一定是我这个
    public static final String HEADER_STRING = "token";

    @Autowired
    private UserService userService;

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
        String token = httpServletRequest.getHeader(HEADER_STRING);

        // token解析
        if (StringUtils.isNotBlank(token)) {
            JwtTokenUtil jwtTokenUtil = new JwtTokenUtil();
            String userName = jwtTokenUtil.getUsernameFromToken(token);

            // token解析成功付与権限
            if (userName != null && SecurityContextHolder.getContext().getAuthentication() == null) {
                UserDetails userDetails = userService.loadUserByUsername(userName);

                // 验证token是否有効期限内
                if (jwtTokenUtil.validateToken(token, userDetails)) {
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(
                            userDetails, null, userDetails.getAuthorities());
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(
                            httpServletRequest));

                    // 権限付与
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                }
            }
        }

        // filterChain继续执行
        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }
}
