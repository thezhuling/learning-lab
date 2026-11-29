package com.zhuling.user.service;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.user.bean.User;

import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-11-23 20:31
 */
public interface UserService {
    List<JSONObject> userList(JSONObject page_parameter);

    int removeUserById(int user_id);

    int addUser(User user);

    JSONObject login(JSONObject user);
}
