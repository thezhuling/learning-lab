package com.zhuling.example.service;

import com.alibaba.fastjson.JSONObject;

import java.util.List;

public interface UserService {
    List<JSONObject> getUserList() throws Exception;

    JSONObject getUserByName(String username) throws Exception;
}
