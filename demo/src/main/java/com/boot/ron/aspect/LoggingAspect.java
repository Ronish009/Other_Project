package com.boot.ron.aspect;

import com.boot.ron.entity.Product;
import com.boot.ron.entity.User;
import org.aspectj.lang.JoinPoint;
import org.aspectj.lang.ProceedingJoinPoint;
import org.aspectj.lang.annotation.Around;
import org.aspectj.lang.annotation.Aspect;
import org.aspectj.lang.annotation.Before;
import org.aspectj.lang.annotation.Pointcut;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

@Component
@Aspect
public class LoggingAspect {

    @Autowired
    User user;

    //@Pointcut("execution(* com.boot.ron.service.ProductService.addProduct(..))")
    //@Pointcut("within(com.boot.ron.service.ProductService)") //all the function within class
    //@Pointcut("@annotation(org.springframework.web.bind.annotation.PostMapping)") //wherever particular annotation will be present at method
    @Pointcut("target(com.boot.ron.service.ProductService)") //whenever target object is invoked
    //@Pointcut("@target(org.springframework.stereotype.Service)") //@Target is used for annotation inside the class
    public void NamePointCut(){

    }

    //@Around("execution(* com.boot.ron.service.ProductService.addProduct(..))")
    @Around("NamePointCut()")
    public Object Logging(ProceedingJoinPoint pjp) throws Throwable {
        System.out.println("Aspect log called");
        System.out.println(user);
        Object result = pjp.proceed();
        if(result instanceof Product prod) {
            System.out.println(prod.getId());
        }

        System.out.println("After Aspect log called");
       return result;
    }
}
