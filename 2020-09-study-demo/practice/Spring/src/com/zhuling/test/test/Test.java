package com.zhuling.test.test;

import com.zhuling.test.service.UserService;
import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-17 17:36
 */
public class Test {

    public static void main(String[] args) {
        String xml_Path = "applicationContext.xml";
        ApplicationContext context = new ClassPathXmlApplicationContext(xml_Path);
        UserService proxyUserService = (UserService) context.getBean("userService");
        proxyUserService.findUserById(1);
        proxyUserService.addUser();
        proxyUserService.updateUser();
        proxyUserService.deleteUser();
    }
}
