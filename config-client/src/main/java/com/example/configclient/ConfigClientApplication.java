package com.example.configclient;

import org.springframework.beans.factory.annotation.Value;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@RestController
public class ConfigClientApplication {

    @Value("${foo:default_foo}")
    private String foo;

    @Value("${democonfigclient.message:hello default}")
    private String message;

    @GetMapping("/foo")
    public String getFoo() {
        return foo;
    }

    @GetMapping("/message")
    public String getMessage() {
        return message;
    }

    public static void main(String[] args) {
        SpringApplication.run(ConfigClientApplication.class, args);
    }
}
