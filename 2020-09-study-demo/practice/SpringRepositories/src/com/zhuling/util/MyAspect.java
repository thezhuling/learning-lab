package com.zhuling.util;


import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

/**
 * @program: SpringRepositories
 * @description:
 * @author: Zhuling
 * @create: 2019-08-28 02:57
 */
public class MyAspect {
    public void commit() {
        System.out.println("提交事务");
    }

    public void rollback() {
        System.out.println("回滚事务");
    }

    public void beginTransaction() {
        System.out.println("开启事务");
    }

    @Around("execution(* com.zhuling.service.AccountServiceImpl.addAccount(..))")
    public Object transfer(ProceedingJoinPoint joinPoint) {
        Object proceed = null;
        try {
            this.beginTransaction();
            proceed = joinPoint.proceed();
//            int i = 1/ 0;
            this.commit();
        } catch (Throwable t) {
            t.printStackTrace();
            this.rollback();
        }
        return proceed;
    }
}
