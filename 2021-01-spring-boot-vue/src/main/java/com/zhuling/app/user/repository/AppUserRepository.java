package com.zhuling.app.user.repository;

import com.zhuling.app.user.dto.AppUserDto;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

/**
 * @Description: app_user Repository
 * @Author liuzh
 * @Date 2021/1/5 11:22
 * @Version 1.0
 */
@Repository
public interface AppUserRepository extends JpaRepository<AppUserDto, Integer> {
}
