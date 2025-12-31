package com.example.demoExec;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.scheduling.annotation.EnableScheduling;

@SpringBootApplication
@EnableScheduling
public class DemoExecApplication {

	public static void main(String[] args) {
		SpringApplication.run(DemoExecApplication.class, args);
	}

}
