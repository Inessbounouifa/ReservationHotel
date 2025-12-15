package org.example.paymentservice.dto;

import lombok.Data;

@Data
public class PaymentRequestDTO {
    private double montant;
    private String methode;
    private Long reservationId;
}