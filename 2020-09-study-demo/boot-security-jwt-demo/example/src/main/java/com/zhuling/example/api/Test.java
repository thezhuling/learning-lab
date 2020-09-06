package com.zhuling.example.api;

import com.zhuling.example.model.ApiResult;
import org.springframework.security.access.annotation.Secured;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/9/4 20:48
 **/
@RestController
@RequestMapping("/test")
public class Test {

    @GetMapping("/hello")
    public ApiResult hello() {
        System.out.println("all user");
        return ApiResult.ok();
    }

    @GetMapping("/userHello")
    @Secured("ROLE_USER")
    public ApiResult userHello() {
        System.out.println("user");
        return ApiResult.ok();
    }

    @GetMapping("/adminHello")
    @Secured("ROLE_ADMIN")
    public ApiResult adminHello() {
        System.out.println("admin");
        return ApiResult.ok();
    }
}
