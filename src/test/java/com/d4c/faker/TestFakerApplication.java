package com.d4c.faker;

import org.springframework.boot.SpringApplication;

public class TestFakerApplication {

    public static void main(String[] args) {
        SpringApplication.from(FakerApplication::main).with(TestcontainersConfiguration.class).run(args);
    }

}
