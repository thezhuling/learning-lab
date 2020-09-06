package com.zhuling.test.service;

import com.zhuling.test.po.User;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-17 17:38
 */
public interface UserService {
    User findUserById(int user_id);

    void addUser();

    void updateUser();

    void deleteUser();
}
