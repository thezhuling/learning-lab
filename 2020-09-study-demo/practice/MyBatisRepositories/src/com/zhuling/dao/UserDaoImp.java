package com.zhuling.dao;

import com.zhuling.po.User;
import org.mybatis.spring.support.SqlSessionDaoSupport;

/**
 * @program: MyBatisRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-11-16 15:04
 */
public class UserDaoImp extends SqlSessionDaoSupport implements UserDao {
    @Override
    public User findUserById(int user_id) {
        return this.getSqlSession().selectOne("test.findUserById", user_id);
    }
}
