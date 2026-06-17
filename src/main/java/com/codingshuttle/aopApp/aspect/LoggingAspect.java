package com.codingshuttle.aopApp.aspect;


import lombok.extern.slf4j.Slf4j;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.hibernate.annotations.CollectionId;
import org.springframework.stereotype.Component;

//@Aspect
@Component
@Slf4j
public class LoggingAspect {

    @Before("execution(* orderPackage(..))")
    public void beforeOrderPackage(JoinPoint joinPoint){
        log.info("Before orderPackage caled from LoggingAspect.kind ,{}" ,joinPoint.getKind());
        log.info("Before orderPackage caled from LoggingAspect signature,{}" ,joinPoint.getSignature());
    }

    @Before("within(com.codingshuttle.aopApp..* )")
    public void beforeServiceImplCalls(){
        log.info("Service Impl calls ");
    }

    @Before("@annotation(com.codingshuttle.aopApp.aspect.MyLogging)")
    public void beforeTransactionalAnnotationCalls(){
        log.info("Before Transactional annotaion calls  ");
    }

}
