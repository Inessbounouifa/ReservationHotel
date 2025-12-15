package org.example.reservationservice.model;

import lombok.Data;
import java.time.LocalDate;

@Data
public class Paiement {
    private Long id;
    private double montant;
    private LocalDate datePaiement;
    private String methode;
    private String status; // Ex: "VALIDE", "REFUSE"
    private Long reservationId;
}