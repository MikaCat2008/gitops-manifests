package com.example.demo;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HelloController {
    @GetMapping("/")
    public String index() {
        return "GitOps CI/CD Pipeline v1.0.0 - PA-25-1";
    }

    @GetMapping("/health")
    public String health() {
        return "OK";
    }
}
