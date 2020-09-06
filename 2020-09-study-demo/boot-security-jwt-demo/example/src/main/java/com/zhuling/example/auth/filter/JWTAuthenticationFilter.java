package com.zhuling.example.auth.filter;

import com.zhuling.example.auth.cache.Cache;
import com.zhuling.example.auth.cache.CacheName;
import com.zhuling.example.auth.model.UserDetail;
import com.zhuling.example.auth.provide.JwtProvider;
import com.zhuling.example.constant.JwtProperties;
import lombok.extern.log4j.Log4j2;
import org.apache.commons.lang3.StringUtils;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.web.authentication.WebAuthenticationDetailsSource;
import org.springframework.web.filter.OncePerRequestFilter;

import javax.annotation.Resource;
import javax.servlet.FilterChain;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;
import java.io.IOException;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/4 10:35
 **/
@Log4j2
public class JWTAuthenticationFilter extends OncePerRequestFilter {

    @Resource
    private Cache caffeineCache;

    @Resource
    private JwtProvider jwtProvider;

    @Override
    protected void doFilterInternal(HttpServletRequest httpServletRequest, HttpServletResponse httpServletResponse, FilterChain filterChain) throws ServletException, IOException {
        log.info("JWT过滤器通过校验请求头token进行自动登录...");
        // 拿到Authorization请求头内的信息
        String authToken = jwtProvider.getToken(httpServletRequest);

        if (StringUtils.isNotBlank(authToken) && authToken.startsWith(JwtProperties.tokenPrefix)) {
            // 去掉token前缀(Bearer )，拿到真实token
            authToken = authToken.substring(JwtProperties.tokenPrefix.length());

            // 拿到token里面的登录账号
            String username = jwtProvider.getSubjectFromToken(authToken);
            if (StringUtils.isNotBlank(username) && SecurityContextHolder.getContext().getAuthentication() == null) {
                // 查询用户
                UserDetail userDetails = caffeineCache.get(CacheName.USER, username, UserDetail.class);
                // 拿到用户信息后验证用户信息与token
                if (userDetails != null && jwtProvider.validateToken(authToken, userDetails)) {
                    // 组装authentication对象，构造参数是Principal Credentials 与 Authorities
                    // 后面的拦截器里面会用到 grantedAuthorities 方法
                    UsernamePasswordAuthenticationToken authentication = new UsernamePasswordAuthenticationToken(userDetails, userDetails.getPassword(), userDetails.getAuthorities());
                    // 将authentication信息放入到上下文对象中
                    SecurityContextHolder.getContext().setAuthentication(authentication);
                    authentication.setDetails(new WebAuthenticationDetailsSource().buildDetails(httpServletRequest));
                    log.info("JWT过滤器通过校验请求头token自动登录成功, user : {}", userDetails.getUsername());
                }
            }
        }
        filterChain.doFilter(httpServletRequest, httpServletResponse);
    }
}
