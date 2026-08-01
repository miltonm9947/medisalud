package com.medisalud;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class AgendamientoCitasApplication {

    public static void main(String[] args) {
        SpringApplication.run(AgendamientoCitasApplication.class, args);
    }
}
