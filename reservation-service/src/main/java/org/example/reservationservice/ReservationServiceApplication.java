package org.example.reservationservice;

import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.cloud.openfeign.EnableFeignClients;
import org.springframework.hateoas.config.EnableHypermediaSupport;

@EnableFeignClients
@EnableHypermediaSupport(type = EnableHypermediaSupport.HypermediaType.HAL)
@SpringBootApplication
public class ReservationServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(ReservationServiceApplication.class, args);
	}

	@org.springframework.context.annotation.Bean
	org.springframework.boot.CommandLineRunner start(
			org.example.reservationservice.Repository.ReservationRepository reservationRepository) {
		return args -> {
			org.example.reservationservice.Entity.Reservation res = new org.example.reservationservice.Entity.Reservation();
			res.setClientName("Test User");
			res.setDateDebut(java.time.LocalDate.now());
			res.setDateFin(java.time.LocalDate.now().plusDays(3));
			res.setStatus("CONFIRMEE");
			res.setHotelId(1L); // ID existant dans hotel-service
			res.setChambreId(1L); // ID existant dans hotel-service
			reservationRepository.save(res);
		};
	}
}
