package com.example.demo;

import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class WeShopApplication {

	public static void main(String[] args) {
		SpringApplication.run(WeShopApplication.class, args);
	}

	@Bean
	CommandLineRunner commandLineRunner() {

		return args -> {

		};
	}
}
