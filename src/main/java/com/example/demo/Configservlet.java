package com.example.demo;

import org.springframework.context.annotation.Configuration;
import org.springframework.boot.web.servlet.ServletRegistrationBean;
import org.springframework.context.annotation.Bean;

@Configuration
public class Configservlet {

    @Bean
    public ServletRegistrationBean<MiServlet> miServlet() {
        return new ServletRegistrationBean<>(new MiServlet(), "/mi-servlet");
        
    }
}