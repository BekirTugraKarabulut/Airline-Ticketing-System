package com.airline_ticketing_system.starter;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.boot.persistence.autoconfigure.EntityScan;
import org.springframework.context.annotation.ComponentScan;
import org.springframework.data.jpa.repository.config.EnableJpaRepositories;

@EntityScan(basePackages = "com.airline_ticketing_system")
@ComponentScan(basePackages = "com.airline_ticketing_system")
@EnableJpaRepositories(basePackages = "com.airline_ticketing_system")
@SpringBootApplication
public class AirlineTicketingSystemApplication {

	public static void main(String[] args) {
		SpringApplication.run(AirlineTicketingSystemApplication.class, args);
	}

}
