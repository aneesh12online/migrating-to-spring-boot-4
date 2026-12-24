package com.example.features;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.resilience.annotation.EnableResilientMethods;

@SpringBootApplication
@EnableResilientMethods
public class FeaturesApplication {
    public static void main(String[] args) {
        SpringApplication.run(FeaturesApplication.class, args);
    }
}
