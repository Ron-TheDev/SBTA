package com.example.sbta;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.EnableAutoConfiguration;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = "com.example.sbta")
@EnableAutoConfiguration
public class SbtaApplication {

	public static void main(String[] args) {
		SpringApplication.run(SbtaApplication.class, args);
	}

}
