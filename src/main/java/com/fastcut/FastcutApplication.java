package com.fastcut;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.fastcut")
public class FastcutApplication {

    public static void main(String[] args) {
        SpringApplication.run(FastcutApplication.class, args);
    }

}
