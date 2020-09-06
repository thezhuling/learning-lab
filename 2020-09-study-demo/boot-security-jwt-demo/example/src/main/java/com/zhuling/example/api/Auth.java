package com.zhuling.example.api;

import com.zhuling.example.auth.provide.JwtProvider;
import com.zhuling.example.auth.service.AuthService;
import com.zhuling.example.constant.ApiStatus;
import com.zhuling.example.model.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import javax.servlet.http.HttpServletRequest;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/9/3 03:07
 **/
@RestController
@RequestMapping("/auth")
@Slf4j
public class Auth {

    @Resource
    private AuthService authService;

    @Resource
    private JwtProvider jwtProvider;

    @GetMapping("/logout")
    public ApiResult logout() {
        try {
            return authService.logout();
        } catch (Exception e) {
            log.error(e.getMessage());
            return ApiResult.error(ApiStatus.ERROR.getMessage());
        }
    }

    @PostMapping("/refresh")
    public ApiResult refreshToken(HttpServletRequest request) {
        return authService.refreshToken(jwtProvider.getToken(request));
    }
}
