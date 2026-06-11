package com.complaint_tracker;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class ComplaintTrackerApplication {

	public static void main(String[] args) {
		SpringApplication.run(ComplaintTrackerApplication.class, args);
	}
//RuntimeException("User not found with id: " + dto.getUserId()))
}
