package com.codingshuttle.aopApp.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.*;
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

    @AfterReturning(value = "allServiceMethodsPointCut()", returning = "returnedObj")
    public void afterServiceMethodCalls(JoinPoint joinPoint ,Object returnedObj){
        log.info("After returnig advice method calll , {} " , joinPoint.getSignature());
        log.info("After returnig returned valur  , {} " ,returnedObj  );
    }

    @Pointcut("execution(* com.codingshuttle.aopApp.services.impl.*.*(..))")
    public void allServiceMethodsPointsCuts(){

    }
}
