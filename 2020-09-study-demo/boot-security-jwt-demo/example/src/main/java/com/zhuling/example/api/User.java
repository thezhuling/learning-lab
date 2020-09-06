package com.zhuling.example.api;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.constant.ApiStatus;
import com.zhuling.example.model.ApiResult;
import com.zhuling.example.service.UserService;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/9/3 02:13
 **/
@RestController
@RequestMapping("/user")
@Slf4j
public class User {
    @Resource
    private UserService userService;

    @GetMapping("/userList")
    public ApiResult userList() {
        try {
            List<JSONObject> userList = userService.getUserList();
            return ApiResult.ok(userList);
        } catch (Exception e) {
            log.error(e.getMessage());
            return ApiResult.error(ApiStatus.ERROR.getMessage());
        }
    }
}
