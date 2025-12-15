package org.example.reservationservice.Repository;

import org.example.reservationservice.Entity.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface ReservationRepository extends JpaRepository<Reservation, Long> {
    // 🔥 Nouvelle méthode pour l'historique
    List<Reservation> findByClientNameIgnoreCase(String clientName);
}
