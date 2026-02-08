package com.f1.management;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class F1ManagementApplication {
    public static void main(String[] args) {
        SpringApplication.run(F1ManagementApplication.class, args);
        System.out.println("🏎️  F1 Management API is running on http://localhost:8080");
        System.out.println("📚 Swagger UI: http://localhost:8080/swagger-ui.html");
    }
}
