package org.example.reservationservice.model;

import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

import java.util.Map;

@Data
public class Chambre {
    private Long id;
    private String numero;
    private double prix;

    private Long hotelId;
}
