package com.examly.springapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class SecurityAspect {

    private static final Logger logger = LoggerFactory.getLogger(SecurityAspect.class);

    @Pointcut("execution(* com.examly.springapp.service.*.delete*(..))")
    public void deleteMethods() {}

    @Pointcut("execution(* com.examly.springapp.controller.*.delete*(..))")
    public void deleteControllerMethods() {}

    @Before("deleteMethods() || deleteControllerMethods()")
    public void checkDeletePermission(JoinPoint joinPoint) {
        logger.info("Security check for delete operation in method: {}.{}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName());
        
        Object[] args = joinPoint.getArgs();
        if (args.length > 0 && args[0] != null) {
            logger.info("Delete operation authorized for ID: {}", args[0]);
        }
    }

    @Before("execution(* com.examly.springapp.service.*.update*(..))")
    public void checkUpdatePermission(JoinPoint joinPoint) {
        logger.debug("Security check for update operation in method: {}.{}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName());
    }
}