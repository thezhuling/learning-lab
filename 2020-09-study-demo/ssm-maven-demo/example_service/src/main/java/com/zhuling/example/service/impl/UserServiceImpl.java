package com.zhuling.example.service.impl;

import com.alibaba.fastjson.JSONArray;
import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.dao.UserDao;
import com.zhuling.example.service.UserService;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.security.core.userdetails.UserDetails;
import org.springframework.security.core.userdetails.UsernameNotFoundException;
import org.springframework.stereotype.Service;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service("userService")
public class UserServiceImpl implements UserService {

    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);

    @Autowired
    private UserDao userDao;

    @Override
    public UserDetails loadUserByUsername(String user_name) throws UsernameNotFoundException {
        // 根据用户名获取用户信息
        JSONObject user_info = userDao.findUserByName(user_name);
        // 判断是否为空
        Optional.ofNullable(user_info).orElseThrow(() -> new UsernameNotFoundException("用户尚未注册"));
        // 获取用户角色信息
        JSONArray roles = user_info.getJSONArray("roles");
        List<SimpleGrantedAuthority> authorities = getAuthority(roles);
        // 封装user_info到UserDetails中
        User user = new User(user_info.getString("user_name"), user_info.getString("password"), user_info.getIntValue("status") == 0 ? false : true, true, true, true, authorities);
        HttpServletRequest request = ((ServletRequestAttributes) (RequestContextHolder.currentRequestAttributes())).getRequest();
        request.setAttribute("user_info", user_info);
        request.setAttribute("user_details", user);
        return user;
    }

    private List<SimpleGrantedAuthority> getAuthority(JSONArray roles) {
        List<SimpleGrantedAuthority> authorities = new ArrayList();
        for (int i = 0; i < roles.size(); i++) {
            authorities.add(new SimpleGrantedAuthority(roles.getJSONObject(i).getString("role_name")));
        }
        return authorities;
    }
}
