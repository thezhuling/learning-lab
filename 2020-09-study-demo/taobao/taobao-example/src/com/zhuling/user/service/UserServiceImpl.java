package com.zhuling.user.service;

import com.alibaba.fastjson.JSONObject;
import com.zhuling.user.bean.User;
import com.zhuling.mapper.user.UserDao;
import org.springframework.stereotype.Service;

import javax.annotation.Resource;
import java.util.List;

/**
 * @program: SSM
 * @description:
 * @author: Zhuling
 * @create: 2019-11-23 20:31
 */
@Service("userService")
public class UserServiceImpl implements UserService {
    @Resource
    private UserDao userDao;

    @Override
    public List<JSONObject> userList(JSONObject page_parameter) {
        return userDao.userList(page_parameter);
    }

    @Override
    public int removeUserById(int user_id) {
        return userDao.removeUserById(user_id);
    }

    @Override
    public int addUser(User user) {
        return userDao.insertUser(user);
    }

    @Override
    public JSONObject login(JSONObject user) {
        return userDao.findUser(user.getString("telephone"));
    }
}
