package com.examly.springapp.aop;

import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.AfterReturning;
import org.aspectj.lang.annotation.Aspect;
import org.springframework.stereotype.Component;

@Aspect
@Component
public class LoggingAspect {

    @AfterReturning("execution(* com.examly.springapp.controller.*.*(..))")
    public void logAfterControllerMethods(JoinPoint joinPoint) {
        System.out.println("Executed: " + joinPoint.getSignature());
    }
}

