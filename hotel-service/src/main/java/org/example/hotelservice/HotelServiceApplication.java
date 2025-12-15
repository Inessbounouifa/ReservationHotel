package org.example.hotelservice;

import org.example.hotelservice.Entity.Chambre;
import org.example.hotelservice.Entity.Hotel;
import org.example.hotelservice.Repository.ChambreRepository;
import org.example.hotelservice.Repository.HotelRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;

@SpringBootApplication
public class HotelServiceApplication {

	public static void main(String[] args) {
		SpringApplication.run(HotelServiceApplication.class, args);
	}

	@Bean
	CommandLineRunner start(HotelRepository hotelRepository, ChambreRepository chambreRepository) {
		return args -> {

			Hotel h1 = hotelRepository.save(new Hotel("Hotel Sofitel", "Casablanca"));
			Hotel h2 = hotelRepository.save(new Hotel("Hotel Four Seasons", "Marrakech"));

			chambreRepository.save(new Chambre("101", 800, h1));
			chambreRepository.save(new Chambre("102", 1200, h1));

			chambreRepository.save(new Chambre("201", 1500, h2));
			chambreRepository.save(new Chambre("202", 1750, h2));
		};
	}
}
