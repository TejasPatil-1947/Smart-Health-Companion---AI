package com.Tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class HealthCompanionAiApplication {

	public static void main(String[] args) {
		SpringApplication.run(HealthCompanionAiApplication.class, args);
	}

}
