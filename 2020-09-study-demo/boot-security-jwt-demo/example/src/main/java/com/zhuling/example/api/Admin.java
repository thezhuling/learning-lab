package com.zhuling.example.api;

import com.zhuling.example.model.ApiResult;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/9/3 12:32
 **/
@RestController
@RequestMapping("/admin")
@Slf4j
public class Admin {
    @GetMapping("/getSysMenu")
    public ApiResult getSysMenu() {
        return ApiResult.ok();
    }
}
