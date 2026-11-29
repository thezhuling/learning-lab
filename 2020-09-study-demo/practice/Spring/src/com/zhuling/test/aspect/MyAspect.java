package com.zhuling.test.aspect;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.springframework.stereotype.Component;

/**
 * @program: SpringDemo
 * @description:
 * @author: Zhuling
 * @create: 2019-11-19 19:55
 */

@Component("myAspect")
@Aspect
public class MyAspect {


    // 声明公共切入点
    @Pointcut("execution(* com.zhuling.test.service.*.*(..))")
    private void myPointCut() {
    }

    // 前置通知
//    @Before(value = "myPointCut()")
    public void myBefore(JoinPoint joinPoint) {
        System.out.println("前置通知:" + joinPoint.getSignature().getName());
    }

    // 后置通知
//    @AfterReturning(value = "myPointCut()",returning = "ret")
    public void myAfter(JoinPoint joinPoint, Object ret) {
        System.out.println("后置通知:" + joinPoint.getSignature().getName() + "-->" + ret);
    }


    // 环绕通知
//    @Around(value = "myPointCut()")
    public Object myAround(ProceedingJoinPoint joinPoint) throws Throwable {
        System.out.println("鸡首");
        Object result = joinPoint.proceed();
        System.out.println("凤尾");
        return result;
    }

    // 异常通知
//    @AfterThrowing(value = "myPointCut()",throwing = "throwable")
    public void myAfterThrowing(JoinPoint joinPoint, Throwable throwable) {
        int i = 1 / 0;
        System.out.println("抛出异常通知:" + throwable.getMessage());
    }

    // 最终通知
    @After(value = "myPointCut()")
    public void finalAdvice(JoinPoint joinPoint) {
        System.out.println("最终通知");
    }
}
