package com.boot.ron.controller;

import com.boot.ron.entity.Employee;
import com.boot.ron.entity.User;
import jakarta.annotation.PostConstruct;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.context.annotation.Scope;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/")
@Scope("request")
public class EmployeeController {
    @Autowired
    User user;

    @Autowired
    Employee employee;

    @PostConstruct
    public void init(){
        System.out.println("EmployeeController HashCode :" +this.hashCode()+
                "  User Object HashCode :" +user.hashCode()+
                "  Employee Object HashCode :" +employee.hashCode());
    }

    @GetMapping("/fetchuser1")
    public ResponseEntity<String> fetchUser(){
        System.out.println("Welcome Ronish");
        return ResponseEntity.status(HttpStatus.OK).body("Welcome EmployeeController");
    }
}
