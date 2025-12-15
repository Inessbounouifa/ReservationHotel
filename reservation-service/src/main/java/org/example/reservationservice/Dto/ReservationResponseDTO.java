package org.example.reservationservice.Dto;
import lombok.Data;
import org.example.reservationservice.model.Chambre;
import org.example.reservationservice.model.Hotel;

import java.time.LocalDate;

@Data
public class ReservationResponseDTO {
    private Long id;
    private String clientName;
    private LocalDate dateDebut;
    private LocalDate dateFin;
    private String status;

    private Long chambreId;
    private Long hotelId;

    private Chambre chambre;
    private Hotel hotel;
}
