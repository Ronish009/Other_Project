package com.boot.ron.controller;


import com.boot.ron.filter.ScopeAuth;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.concurrent.StructuredTaskScope;

@RestController
@RequestMapping("/order")
public class SampleController {

    Logger logger = LoggerFactory.getLogger(SampleController.class);
    @RequestMapping("/hello")
    public ResponseEntity<String> sayHello() throws InterruptedException {
        logger.info("Request Started : sayHello");
        Thread.sleep(5000);
        return ResponseEntity.ok("Hello World");
    }

    @RequestMapping("/")
    public String sayHello1()   {
        logger.info("Request Started : sayHello1");
        return "Hello World";
    }

    @RequestMapping("/security-demo/test")
    public String test()   {
        var authentication = SecurityContextHolder.getContext().getAuthentication();
        logger.info("Return Base line User :");
        return authentication!=null?authentication.getName():null;
    }


    @RequestMapping("/security-demo/stuctured")
    public String structured()   {
        try(var scope= new StructuredTaskScope.ShutdownOnSuccess<String>()){
            var sub = scope.fork( ()->{
             //var authentication = SecurityContextHolder.getContext().getAuthentication();
                var authentication = ScopeAuth.AUTH.get();
                return "Thread Local : " +(authentication!=null?authentication.getName():"null");

        });
            scope.join();
            return sub.get();
        } catch (InterruptedException e) {
            throw new RuntimeException(e);
        }
    }
}
