package org.example.reservationservice.client;

import org.example.reservationservice.model.Paiement;
import org.example.reservationservice.model.PaymentRequest;
import org.springframework.cloud.openfeign.FeignClient;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;

@FeignClient(name = "PAYMENT-SERVICE")
public interface PaymentRestClient {

    @PostMapping("/payments/process")
    Paiement processPayment(@RequestBody PaymentRequest request);

    @GetMapping("/payments/reservation/{id}")
    Paiement getPaymentByReservationId(@PathVariable("id") Long id);
}
