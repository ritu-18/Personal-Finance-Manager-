package com.showtime.screen_service;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;

@SpringBootApplication
@EnableFeignClients
public class ScreenServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ScreenServiceApplication.class, args);
	}

}
