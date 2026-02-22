package com.naleesha.springbootlab03;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.*;

@SpringBootApplication
@RestController
public class SpringbootLab03Application {

    public static void main(String[] args) {
        SpringApplication.run(SpringbootLab03Application.class, args);
    }

    @GetMapping("/")
    public String rootEndpoint() {
        return "Hello world!";
    }

    @GetMapping("/hello")
    public String helloEndpoint(@RequestParam(value = "name", defaultValue = "World") String name) {
        return "Hello " + name + "!";
    }

    // ===== Practical 4 - නව endpoints =====

    // 1. Basic /greet endpoint
    @GetMapping("/greet")
    public String basicGreet() {
        return "Welcome to Spring Boot!";
    }

    // 2. Path variable එක්ක /greet endpoint
    @GetMapping("/greet/{name}")
    public String greetWithName(@PathVariable String name) {
        return "Hello " + name + "! Welcome to Spring Boot!";
    }

    // 3. Path variable + Query parameter එක්ක /greet endpoint
    @GetMapping("/greet/{name}/custom")
    public String greetWithNameAndMessage(
            @PathVariable String name,
            @RequestParam(value = "message", defaultValue = "Welcome to Spring Boot!") String message) {
        return "Hello " + name + "! " + message;
    }
}