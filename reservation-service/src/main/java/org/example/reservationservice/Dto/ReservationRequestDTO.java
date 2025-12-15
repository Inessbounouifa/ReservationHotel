package org.example.reservationservice.Dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class ReservationRequestDTO {
    private String clientName;
    private Long chambreId;
    private LocalDate dateDebut;
    private LocalDate dateFin;
}
