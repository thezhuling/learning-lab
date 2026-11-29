package com.zhuling.system.requestlog.logaction;

import com.zhuling.system.requestlog.log.RequestLog;
import com.zhuling.tools.BasicsTools;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.Signature;
import org.aspectj.lang.annotation.*;
import org.aspectj.lang.reflect.MethodSignature;
import org.springframework.web.context.request.RequestContextHolder;
import org.springframework.web.context.request.ServletRequestAttributes;

import javax.servlet.http.HttpServletRequest;
import java.lang.reflect.Method;
import java.util.Date;

/**
 * @program: SSM
 * @description: aop的实现类中处理请求记录日志的逻辑
 * @author: Zhuling
 * @create: 2019-12-06 22:27
 */

@Aspect
public class RequestLogAction {
    private static Logger logger = LogManager.getLogger(LogManager.ROOT_LOGGER_NAME);
    //获取开始时间
    private long start_time;
    //获取结束时间
    private long end_time;
    //定义本次log实体
    private RequestLog requestLog = new RequestLog();

    // 切入点：com.zhuling下任意子包下的controller目录下的任意类下的任意方法
    @Pointcut("execution(* com.zhuling.*.controller..*.*(..))")
    private void controllerAspect() {
    }

    // 方法执行之前
    @Before("controllerAspect()")
    public void doBefore() {
        start_time = new Date().getTime();
    }

    /**
     * 方法结束执行
     */
    @After("controllerAspect()")
    public void after() {
        end_time = new Date().getTime();
    }

    /**
     * 方法结束执行后的操作
     */
    @AfterReturning("controllerAspect()")
    public void doAfter() {
        if (requestLog.getExecute_state() == 1 || requestLog.getExecute_state() == -1) {
            requestLog.setExecute_time(end_time - start_time);
            requestLog.setRequest_start_time(BasicsTools.getForDate("yyyy-MM-dd HH:mm:ss SSS"));
            logger.info(requestLog);
            logger.info(">>>>>该请求已交互数据库<<<<<");
        } else {
            logger.info(requestLog);
            logger.info(">>>>>该请求未交互数据库<<<<<");
        }
    }

    /**
     * 方法有异常时的操作
     */
    @AfterThrowing(value = "controllerAspect()", throwing = "e")
    public void doAfterThrow(JoinPoint joinPoint, Throwable e) {
        logger.error(joinPoint.getSignature().getName() + e);
    }


    /**
     * 方法执行
     *
     * @param point
     * @return
     * @throws Throwable
     */
    @Around("controllerAspect()")
    public Object around(ProceedingJoinPoint point) throws Throwable {
        //日志实体对象
        HttpServletRequest request = ((ServletRequestAttributes) RequestContextHolder.getRequestAttributes()).getRequest();
        //获取当前登陆用户信息
//        User loginUser = SessionUtil.getLoginSession(request);
//        if (loginUser == null) {
//            log.setLoginAccount("—— ——");
//        } else {
//            log.setLoginAccount(loginUser.getUserAuth().getIdentity());
//        }

        // 拦截的实体类，就是当前正在执行的controller
        Object target = point.getTarget();
        // 拦截的方法名称。当前正在执行的方法
        String methodName = point.getSignature().getName();
        // 拦截的方法参数
        Object[] args = point.getArgs();
        // 拦截的放参数类型
        Signature sig = point.getSignature();
        MethodSignature msig = null;
        if (!(sig instanceof MethodSignature)) {
            throw new IllegalArgumentException("该注解只能用于方法");
        }
        msig = (MethodSignature) sig;
        Class[] parameterTypes = msig.getMethod().getParameterTypes();

        Object object = null;

        Method method = null;
        try {
            method = target.getClass().getMethod(methodName, parameterTypes);
        } catch (Exception e) {
            logger.error(e);
        }


        if (null != method) {
            // 判断是否包含自定义RequestLog的注解
            if (method.isAnnotationPresent(com.zhuling.system.requestlog.annotation.RequestLog.class)) {
                com.zhuling.system.requestlog.annotation.RequestLog requestLog = method.getAnnotation(com.zhuling.system.requestlog.annotation.RequestLog.class);
                this.requestLog.setModule(requestLog.module());
                this.requestLog.setMethod(requestLog.methods());
                this.requestLog.setLogin_ip(getIp(request));
                this.requestLog.setRequest_url(request.getRequestURI());

                try {
                    object = point.proceed();
                    this.requestLog.setDescription("success");
                    this.requestLog.setExecute_state((short) 1);
                } catch (Throwable e) {
                    // TODO Auto-generated catch block
                    this.requestLog.setDescription("fail");
                    this.requestLog.setExecute_state((short) -1);
                }
            } else { // 未使用RequestLog注解
                object = point.proceed();
                requestLog.setDescription("未使用RequestLog注解");
                requestLog.setExecute_state((short) 0);
            }
        } else { //不需要拦截直接执行
            object = point.proceed();
            requestLog.setDescription("未拦截");
            requestLog.setExecute_state((short) 0);
        }
        return object;
    }


    /**
     * 获取ip地址
     *
     * @param request
     * @return
     */
    private String getIp(HttpServletRequest request) {
        if (request.getHeader("x-forwarded-for") == null) {
            return request.getRemoteAddr();
        }
        return request.getHeader("x-forwarded-for");
    }

}
