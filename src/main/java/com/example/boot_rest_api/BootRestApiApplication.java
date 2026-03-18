package com.example.boot_rest_api;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.ComponentScan;

@SpringBootApplication
//@Configuration ,@ComponentScan, @EnableAutoConfiguration
public class BootRestApiApplication {

	public static void main(String[] args) {
		SpringApplication.run(BootRestApiApplication.class, args);
	}

}
