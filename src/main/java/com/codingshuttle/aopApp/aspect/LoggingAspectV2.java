package com.codingshuttle.aopApp.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.hibernate.query.criteria.JpaInPredicate;
import org.springframework.stereotype.Component;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.context.annotation.ApplicationScope;

@Aspect
@Component
@Slf4j

public class LoggingAspectV2 {

    @Before("allServiceMethodsPointsCuts()")
    public void beforeServiceMethodCalls(JoinPoint joinPoint ){
        log.info("Before advice method calls , {}" , joinPoint.getSignature());

    }

    @Pointcut("execution(* com.codingshuttle.aopApp.services.impl.*.*(..))")
    public void allServiceMethodsPointsCuts(){

    }
}
