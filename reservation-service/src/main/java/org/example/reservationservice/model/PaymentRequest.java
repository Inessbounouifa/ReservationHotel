package org.example.reservationservice.model;
import lombok.Data;

@Data
public class PaymentRequest {
    private double montant;
    private String methode;
    private Long reservationId;
}