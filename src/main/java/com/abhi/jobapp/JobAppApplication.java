package com.abhi.jobapp;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.web.servlet.support.SpringBootServletInitializer;

@SpringBootApplication
public class JobAppApplication {

    public static void main(String[] args) {

        System.out.println("helllo spring boot from abhi");
        SpringApplication.run(JobAppApplication.class, args);
    }

}
