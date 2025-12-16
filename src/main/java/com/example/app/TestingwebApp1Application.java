package com.example.app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestMethod;
import org.springframework.web.bind.annotation.RestController;

@SpringBootApplication
@ComponentScan(basePackages = "com.example.mypackage")
@RestController
public class TestingwebApp1Application {

	public static void main(String[] args) {
		System.out.println("Hello World, this is First Spring Boot Test");
		SpringApplication.run(TestingwebApp1Application.class, args);
	}

	@RequestMapping(value = "/", method = RequestMethod.GET)
	String home() {
		return "Welcome to Hello World!";
	}
	
}
