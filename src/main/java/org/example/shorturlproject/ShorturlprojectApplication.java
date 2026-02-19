package org.example.shorturlproject;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@EnableCaching
@SpringBootApplication
public class ShorturlprojectApplication {

	public static void main(String[] args) {
		SpringApplication.run(ShorturlprojectApplication.class, args);
	}

}
