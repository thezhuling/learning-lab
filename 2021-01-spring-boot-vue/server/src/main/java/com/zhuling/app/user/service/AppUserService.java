package com.zhuling.app.user.service;

import com.zhuling.app.user.dto.AppUserDto;
import com.zhuling.app.user.repository.AppUserRepository;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import javax.annotation.Resource;
import java.util.List;

/**
 * @Description: appUserService
 * @Author liuzh
 * @Date 2021/1/5 12:10
 * @Version 1.0
 */
@Service
@Slf4j
@Transactional
public class AppUserService {
    @Resource
    private AppUserRepository appUserRepository;

    public void addAppUser(AppUserDto appUserDto) {
        appUserRepository.save(appUserDto);
    }

    public List<AppUserDto> appUserList() {
        return appUserRepository.findAll();
    }
}
