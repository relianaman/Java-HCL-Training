package com.jecrc.EventManagement;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;

@SpringBootApplication
public class EventManagementApplication {

	public static void main(String[] args) {

		ApplicationContext context = SpringApplication.run(EventManagementApplication.class, args);
	}

}
