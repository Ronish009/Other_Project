package com.boot.ron.secutity;

import com.boot.ron.filter.ScopeAuthBindingFilter;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.config.Customizer;
import org.springframework.security.config.annotation.web.builders.HttpSecurity;
import org.springframework.security.web.SecurityFilterChain;
import org.springframework.security.web.authentication.www.BasicAuthenticationFilter;

@Configuration
public class SecurityConfig {

    @Bean
    SecurityFilterChain securityDemoFilterChain( HttpSecurity http) throws Exception {
         http
                 //Restrict the endpoint
                /* .securityMatcher("/security-demo/**")*/
                 .securityMatcher("/**")
                 //Require Autheticationfor all the endpoint
                 .authorizeHttpRequests(auth->auth.anyRequest().authenticated())
                 //Use Http Basic Authentication for Simplicity
                 .httpBasic(Customizer.withDefaults())
                 //Disable csrf
                 .csrf(csrf->csrf.disable());
                 //.addFilterAfter(new ScopeAuthBindingFilter(), BasicAuthenticationFilter.class)


                 return http.build();
    }
}
