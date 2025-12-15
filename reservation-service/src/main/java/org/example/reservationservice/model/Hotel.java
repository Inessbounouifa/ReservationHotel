package org.example.reservationservice.model;

import lombok.Data;

import java.util.Map;

@Data
public class Hotel {
    private Long id;
    private String nom;
    private String ville;

    private Map<String, Object> _links;
}

