package com.zhuling.factory;

import com.zhuling.service.AccountService;
import com.zhuling.service.AccountServiceImpl;
import com.zhuling.util.MyAspect;

import java.lang.reflect.InvocationHandler;
import java.lang.reflect.Method;
import java.lang.reflect.Proxy;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 01:35
 */
public class MyBeanFactory {
    public static AccountService getAccountService() {
        final AccountService accountService = new AccountServiceImpl();

        MyAspect myAspect = new MyAspect();
        return (AccountService) Proxy.newProxyInstance(MyBeanFactory.class.getClassLoader(), accountService.getClass().getInterfaces(), new InvocationHandler() {
            @Override
            public Object invoke(Object proxy, Method method, Object[] args) throws Throwable {
                Object object = null;
                try {
//                    myAspect.beginTransaction();
                    object = method.invoke(accountService, args);
//                    myAspect.commit();
                } catch (Exception e) {
                    e.printStackTrace();
//                    myAspect.rollback();
                }
                return object;
            }
        });
    }
}
