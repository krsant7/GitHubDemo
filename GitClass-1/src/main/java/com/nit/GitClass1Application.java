package com.nit;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;

import ch.qos.logback.core.recovery.ResilientSyslogOutputStream;

@SpringBootApplication
public class GitClass1Application {

	public static void main(String[] args) {
		SpringApplication.run(GitClass1Application.class, args);
		
	}

}
