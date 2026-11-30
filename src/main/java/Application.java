package com.example.reto;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

// KISS: Keep It Simple, Small - esta clase solo inicia la aplicación
// YAGNI: You Aren't Gonna Need It - sin funcionalidades extra innecesarias
@SpringBootApplication
public class Application {
    public static void main(String[] args) {
        SpringApplication.run(Application.class, args);
    }
}