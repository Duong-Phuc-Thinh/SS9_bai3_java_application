package com.example.ss9_bai3_java_application;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.builder.SpringApplicationBuilder;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class Ss9Bai3JavaApplication extends SpringBootServletInitializer {

    public static void main(String[] args) {
        SpringApplication.run(Ss9Bai3JavaApplication.class, args);
    }

    @Override
    protected SpringApplicationBuilder configure(SpringApplicationBuilder application) {
        return application.sources(Ss9Bai3JavaApplication.class);
    }
}
