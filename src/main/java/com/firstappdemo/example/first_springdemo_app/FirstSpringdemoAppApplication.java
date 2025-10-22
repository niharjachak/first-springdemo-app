package com.firstappdemo.example.first_springdemo_app;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication // this annotation denotes that this is the starter method
public class FirstSpringdemoAppApplication {

    //Server identifies this as the main class.
    // There can be only one main class.


    //starting point of the sprinboot application from where the application runs
	public static void main(String[] args) {

        SpringApplication.run(FirstSpringdemoAppApplication.class, args);
        System.out.println("Hi I am back to learning Spring Boot for development");
        System.out.println("This is my first SpringBoot application !");
	}

}
