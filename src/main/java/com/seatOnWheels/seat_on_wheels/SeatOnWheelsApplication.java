package com.seatOnWheels.seat_on_wheels;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.transaction.annotation.EnableTransactionManagement;

@SpringBootApplication
@EnableTransactionManagement
public class SeatOnWheelsApplication {

	public static void main(String[] args) {
		SpringApplication.run(SeatOnWheelsApplication.class, args);
	}

}
