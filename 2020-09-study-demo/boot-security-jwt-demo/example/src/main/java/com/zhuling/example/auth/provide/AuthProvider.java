package com.zhuling.example.auth.provide;

import com.zhuling.example.auth.model.UserDetail;
import com.zhuling.example.auth.model.UserInfo;
import org.springframework.security.core.context.SecurityContextHolder;

import java.util.List;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/20 22:19
 **/
public class AuthProvider {
    public static UserDetail getUserDetail() {
        return (UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
    }

    public static UserInfo getUserInfo() {
        return ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUserInfo();
    }

    public static String getLoginAccount() {
        return ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUsername();
    }

    public static Integer getUserId() {
        return ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getUserInfo().getUser_id();
    }

    public static List<String> getAuthorities() {
        return ((UserDetail) SecurityContextHolder.getContext().getAuthentication().getPrincipal()).getRoles();
    }
}
