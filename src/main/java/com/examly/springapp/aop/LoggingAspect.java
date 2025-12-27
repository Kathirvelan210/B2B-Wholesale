package com.examly.springapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.*;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    private static final Logger logger = LoggerFactory.getLogger(LoggingAspect.class);

    @Pointcut("execution(* com.examly.springapp.service.*.*(..))")
    public void serviceLayer() {}

    @Pointcut("execution(* com.examly.springapp.controller.*.*(..))")
    public void controllerLayer() {}

    @Before("serviceLayer() || controllerLayer()")
    public void logMethodEntry(JoinPoint joinPoint) {
        logger.info("Entering method: {}.{}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName());
    }

    @AfterReturning(pointcut = "serviceLayer() || controllerLayer()", returning = "result")
    public void logMethodExit(JoinPoint joinPoint, Object result) {
        logger.info("Exiting method: {}.{}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName());
    }

    @AfterThrowing(pointcut = "serviceLayer() || controllerLayer()", throwing = "exception")
    public void logException(JoinPoint joinPoint, Exception exception) {
        logger.error("Exception in method: {}.{} - {}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName(), 
            exception.getMessage());
    }

    @Around("serviceLayer()")
    public Object measureExecutionTime(ProceedingJoinPoint joinPoint) throws Throwable {
        long startTime = System.currentTimeMillis();
        Object result = joinPoint.proceed();
        long endTime = System.currentTimeMillis();
        logger.info("Method {}.{} executed in {} ms", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName(), 
            (endTime - startTime));
        return result;
    }
}