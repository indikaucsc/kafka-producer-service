package com.example.producer;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication(scanBasePackages = {"com.example.producer"})
public class MessageControllerApplication {

	public static void main(String[] args) {
		SpringApplication.run(MessageControllerApplication.class, args);
	}

}
