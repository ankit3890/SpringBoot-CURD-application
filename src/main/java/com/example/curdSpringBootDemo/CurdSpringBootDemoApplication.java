package com.example.curdSpringBootDemo;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.jdbc.autoconfigure.DataSourceAutoConfiguration;

@SpringBootApplication //exclude = {DataSourceAutoConfiguration.class} to avoid use of DB

public class CurdSpringBootDemoApplication {

	static void main(String[] args) {
		SpringApplication.run(CurdSpringBootDemoApplication.class, args);
	}

}


