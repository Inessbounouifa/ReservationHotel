package org.example.reservationservice.client;

import org.example.reservationservice.model.Chambre;
import org.example.reservationservice.model.Hotel;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;

import java.net.URI;

@FeignClient(name = "HOTEL-SERVICE")
public interface HotelRestClient {

    @GetMapping("/api/chambres/{id}")
    Chambre getChambreById(@PathVariable("id") Long id);

    @GetMapping("/api/hotels/{id}")
    Hotel getHotelById(@PathVariable("id") Long id);

    @GetMapping // méthode générique pour suivre les URLs HAL
    Hotel getByUrl(URI uri);
}
