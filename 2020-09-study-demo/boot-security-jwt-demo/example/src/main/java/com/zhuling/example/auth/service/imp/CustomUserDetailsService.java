package com.zhuling.example.auth.service.imp;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.auth.model.RoleInfo;
import com.zhuling.example.auth.model.UserDetail;
import com.zhuling.example.auth.model.UserInfo;
import com.zhuling.example.service.UserService;
import lombok.SneakyThrows;
import lombok.extern.log4j.Log4j2;
import lombok.extern.slf4j.Slf4j;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UserDetailsService;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
import java.util.Optional;

/**
 * @Project Example
 * @Author Juling
 * @Description TODO
 * @Date 2020/8/17 19:20
 **/

@Slf4j
@Service
public class CustomUserDetailsService implements UserDetailsService {
    @Resource
    private UserService userService;

    @SneakyThrows
    @Override
    public UserDetails loadUserByUsername(String username) throws UsernameNotFoundException {
        log.debug("开始登陆验证，用户名为: {}", username);
        JSONObject user_info = userService.getUserByName(username);
        Optional.ofNullable(user_info).orElseThrow(() -> new UsernameNotFoundException("用户名不存在"));// 判断是否为空

        List<RoleInfo> roles = JSONObject.parseArray(user_info.getJSONArray("roles").toJSONString(), RoleInfo.class); // 获取用户角色信息

        UserInfo userInfo = new UserInfo();
        userInfo.setUser_id(user_info.getInteger("user_id"));
        userInfo.setUser_name(user_info.getString("user_name"));
        userInfo.setPassword(user_info.getString("password"));
        userInfo.setEmail(user_info.getString("email"));
        userInfo.setPhone(user_info.getString("phone"));
        userInfo.setStatus(user_info.getInteger("status"));
        userInfo.setRegister_date(user_info.getString("register_date"));

        // 构建UserDetail对象
        UserDetail userDetail = new UserDetail();
        userDetail.setUserInfo(userInfo);
        userDetail.setRoleInfoList(roles);
        return userDetail;
    }
}
