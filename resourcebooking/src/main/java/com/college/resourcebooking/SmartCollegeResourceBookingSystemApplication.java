package com.college.resourcebooking;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class 	SmartCollegeResourceBookingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(SmartCollegeResourceBookingSystemApplication.class, args);
	}

}
