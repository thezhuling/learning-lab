package com.zhuling.example.service.impl;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.example.mapper.UserMapper;
import com.zhuling.example.service.UserService;
import lombok.extern.log4j.Log4j2;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;
@Log4j2
@Service
public class UserServiceImpl implements UserService {

    @Resource
    private UserMapper userMapper;

    @Override
    public List<JSONObject> getUserList() throws Exception {
        return userMapper.getUserList();
    }

    @Override
    public JSONObject getUserByName(String username) throws Exception {
        return userMapper.getUserByName(username);
    }
}
