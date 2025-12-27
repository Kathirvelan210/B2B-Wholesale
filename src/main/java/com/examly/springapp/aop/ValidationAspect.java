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
public class ValidationAspect {

    private static final Logger logger = LoggerFactory.getLogger(ValidationAspect.class);

    @Pointcut("execution(* com.examly.springapp.service.*.add*(..))")
    public void addMethods() {}

    @Pointcut("execution(* com.examly.springapp.service.*.update*(..))")
    public void updateMethods() {}

    @Before("addMethods() || updateMethods()")
    public void validateInput(JoinPoint joinPoint) {
        Object[] args = joinPoint.getArgs();
        for (Object arg : args) {
            if (arg == null) {
                logger.warn("Null parameter detected in method: {}.{}", 
                    joinPoint.getTarget().getClass().getSimpleName(), 
                    joinPoint.getSignature().getName());
                throw new IllegalArgumentException("Input parameter cannot be null");
            }
        }
        logger.debug("Input validation passed for method: {}.{}", 
            joinPoint.getTarget().getClass().getSimpleName(), 
            joinPoint.getSignature().getName());
    }
}