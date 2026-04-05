package com.shopwave;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

/**
 * Application bootstrap class for ShopWave.
 *
 * The {@code @SpringBootApplication} annotation enables auto-configuration,
 * component scanning, and Java configuration support.
 */
@SpringBootApplication
public class ShopWaveStarterApplication {

    public static void main(String[] args) {
        // Start the Spring Boot application context.
        SpringApplication.run(ShopWaveStarterApplication.class, args);
    }
}
