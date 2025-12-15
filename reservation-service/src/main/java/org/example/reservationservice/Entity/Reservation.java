package org.example.reservationservice.Entity;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDate;

@Entity
@Data
@NoArgsConstructor
@AllArgsConstructor
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String clientName;

    private LocalDate dateDebut;
    private LocalDate dateFin;

    // On stocke juste les IDs de l'hôtel et de la chambre
    private Long hotelId;
    private Long chambreId;

    private String status; // ex : "CONFIRMEE", "ANNULEE"
}
