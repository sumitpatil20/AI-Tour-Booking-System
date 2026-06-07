package com.tbs;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class Application {

	//private AppConfig config;
	
	public static void main(String[] args) {
		SpringApplication.run(Application.class, args);
		System.out.println("tour Booking System is up and running ");
	}

}
