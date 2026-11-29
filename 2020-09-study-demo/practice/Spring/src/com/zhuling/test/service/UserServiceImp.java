package com.zhuling.test.service;

import com.zhuling.test.po.User;
import org.springframework.stereotype.Service;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-17 17:41
 */

@Service("userService")
public class UserServiceImp implements UserService {

    @Override
    public User findUserById(int user_id) {
        System.out.println("spring_aop_findUserById");
        return new User();
    }

    @Override
    public void addUser() {
        System.out.println("spring_aop_addUser");
    }

    @Override
    public void updateUser() {
        System.out.println("spring_aop_updateUser");
    }

    @Override
    public void deleteUser() {
        System.out.println("spring_aop_deleteUser");
    }
}
