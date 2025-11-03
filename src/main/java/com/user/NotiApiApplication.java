package com.user;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class NotiApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(NotiApiApplication.class, args);
	}
}
