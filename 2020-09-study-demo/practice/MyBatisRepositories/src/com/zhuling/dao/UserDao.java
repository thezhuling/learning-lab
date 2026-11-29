package com.zhuling.dao;

import com.zhuling.po.User;

/**
 * @program: MyBatisRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-11-16 15:04
 */
public interface UserDao {
    User findUserById(int user_id);
}
