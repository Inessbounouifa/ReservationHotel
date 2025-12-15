package org.example.reservationservice.Controller;

import lombok.RequiredArgsConstructor;
import org.example.reservationservice.Dto.ReservationRequestDTO;
import org.example.reservationservice.Dto.ReservationResponseDTO;
import org.example.reservationservice.service.ReservationService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;

    // ✅ Création d’une réservation
    @PostMapping
    public ReservationResponseDTO createReservation(@RequestBody ReservationRequestDTO request) {
        return reservationService.createReservation(request);
    }

    // ✅ Liste de toutes les réservations
    @GetMapping
    public List<ReservationResponseDTO> getAll() {
        return reservationService.getAllReservations();
    }

    // ✅ Obtenir les détails d'une réservation
    @GetMapping("/{id}")
    public ReservationResponseDTO getById(@PathVariable Long id) {
        return reservationService.getReservation(id);
    }

    // ✅ Historique d’un client
    @GetMapping("/historique")
    public List<ReservationResponseDTO> getHistoriqueByClient(@RequestParam String clientName) {
        return reservationService.getReservationsByClientName(clientName);
    }
}
