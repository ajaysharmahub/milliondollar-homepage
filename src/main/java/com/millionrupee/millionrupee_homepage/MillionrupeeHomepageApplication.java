package com.millionrupee.millionrupee_homepage;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cache.annotation.EnableCaching;

@SpringBootApplication
@EnableCaching
public class MillionrupeeHomepageApplication {

	public static void main(String[] args) {
		SpringApplication.run(MillionrupeeHomepageApplication.class, args);
	}

}
