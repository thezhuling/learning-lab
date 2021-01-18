package com.zhuling.app.user.api;

import com.fasterxml.jackson.databind.ObjectMapper;
import com.zhuling.app.user.cache.AppUserCacheService;
import com.zhuling.app.user.dto.AppUserDto;
import com.zhuling.app.user.service.AppUserService;
import lombok.SneakyThrows;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.redis.core.RedisTemplate;
import org.springframework.scheduling.concurrent.ThreadPoolTaskExecutor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import javax.annotation.Resource;

/**
 * @Description: 用户控制层
 * @Author liuzh
 * @Date 2021/1/4 20:05
 * @Version 1.0
 */
@RestController
@Slf4j
@RequestMapping("/appUser")
public class AppUser {
    @Resource
    private ThreadPoolTaskExecutor threadPoolTaskExecutor;

    @Resource
    private AppUserService appUserService;

    @Resource AppUserCacheService appUserCacheService;

    @Resource
    private RedisTemplate<Object, Object> redisTemplate;

    @PostMapping("/addAppUser")
    public String addAppUser(AppUserDto appUserDto) {
        appUserService.addAppUser(appUserDto);
        return "ok";
    }

    @PostMapping("/updateAppUser")
    public String updateAppUser(AppUserDto appUserDto) {
        appUserService.addAppUser(appUserDto);
        return "ok";
    }

    @SneakyThrows
    @GetMapping("/appUserList")
    public String appUserList() {
        ObjectMapper objectMapper = new ObjectMapper();
        return objectMapper.writeValueAsString(appUserService.appUserList());
    }

    @PostMapping("/testCache")
    public String testCache() {
        appUserCacheService.testCache();
        return "ok";
    }
}
