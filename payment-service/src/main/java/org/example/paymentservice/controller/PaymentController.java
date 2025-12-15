package org.example.paymentservice.controller;

import org.example.paymentservice.dto.PaymentRequestDTO;
import org.example.paymentservice.entity.Paiement;
import org.example.paymentservice.repository.PaiementRepository;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/payments")
public class PaymentController {

    private final PaiementRepository paiementRepository;

    public PaymentController(PaiementRepository paiementRepository) {
        this.paiementRepository = paiementRepository;
    }

    // Endpoint de Traitement (déjà vu)
    @PostMapping("/process")
    public Paiement processPayment(@RequestBody PaymentRequestDTO request) {

        Paiement paiement = new Paiement();
        paiement.setMontant(request.getMontant());
        paiement.setMethode(request.getMethode());
        paiement.setReservationId(request.getReservationId());
        paiement.setDatePaiement(LocalDate.now());
        paiement.setStatus("VALIDE"); // logique simplifiée

        return paiementRepository.save(paiement);
    }


    @GetMapping("/reservation/{id}")
    public Paiement getPaymentByReservationId(@PathVariable("id") Long id) {
        return paiementRepository.findByReservationId(id)
                .orElse(null); // Retourne null ou lance une exception si non trouvé
    }
    @GetMapping
    public List<Paiement> getAllPayments() {
        return paiementRepository.findAll();
    }

}