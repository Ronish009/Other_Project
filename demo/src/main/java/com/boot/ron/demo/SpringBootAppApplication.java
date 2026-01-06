package com.boot.ron.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.ConfigurableApplicationContext;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@SpringBootApplication(scanBasePackages = "com.boot.ron")
@EnableJpaRepositories("com.boot.ron.repository")
@EntityScan("com.boot.ron.entity")
public class SpringBootAppApplication {

	public static void main(String[] args) {

        //SecurityContextHolder.setStrategyName(SecurityContextHolder.MODE_INHERITABLETHREADLOCAL);
        ConfigurableApplicationContext applicationContext = SpringApplication.run(SpringBootAppApplication.class, args);
        System.out.println("context created");
    }

}
