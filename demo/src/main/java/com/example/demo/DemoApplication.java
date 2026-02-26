package com.example.demo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class DemoApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoApplication.class, args);
	}

	@GetMapping("/Hello")
	public String hello(@RequestParam(value = "name", defaultvalue = " world") String name) {
	return String.format( "Hello %s!", name);
	 }

}


