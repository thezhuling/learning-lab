package com.zhuling.test;

import com.zhuling.dao.UserDao;
import com.zhuling.mapper.UserMapper;
import com.zhuling.po.User;
import org.apache.log4j.LogManager;
import org.apache.log4j.Logger;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @program: MyBatisRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-11-16 15:10
 */
public class Test {
    private static final Logger logger = LogManager.getLogger(Test.class);

    @org.junit.Test
    public void test() {
        ApplicationContext ctx = new ClassPathXmlApplicationContext("applicationContext.xml");
        UserMapper userMapper = (UserMapper) ctx.getBean("userMapper");
        User user = userMapper.findUserById(1);
        System.out.println(user);
        logger.info("hi");
    }
}
