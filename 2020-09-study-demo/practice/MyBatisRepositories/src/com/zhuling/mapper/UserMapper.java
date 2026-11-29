package com.zhuling.mapper;

import com.zhuling.po.User;

import java.util.List;

/**
 * @program: MyBatisRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-11-16 16:31
 */
public interface UserMapper {
    User findUserById(int user_id);

    List<User> findUserByName(String username);

    int insertUser(User user);

    int updateUser(User user);

    int deleteUser(int user_id);
}
