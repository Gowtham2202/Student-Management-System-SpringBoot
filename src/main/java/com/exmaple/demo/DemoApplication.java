package com.exmaple.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

    public static void main(String[] args) {
        SpringApplication.run(DemoApplication.class, args);
        System.out.println("==================================");
        System.out.println("✅ Todo API is running!");
        System.out.println("📋 API URL: http://localhost:8089");
        System.out.println("==================================");
    }
}
