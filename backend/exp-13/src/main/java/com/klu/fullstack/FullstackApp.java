package com.klu.fullstack;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.autoconfigure.jdbc.DataSourceAutoConfiguration;

@SpringBootApplication(exclude = {DataSourceAutoConfiguration.class})
public class FullstackApp {

	public static void main(String[] args) {
		SpringApplication.run(FullstackApp.class, args);
		System.out.println("Application running successfully!!");
	}

}