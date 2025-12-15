package org.example.reservationservice.service;

import lombok.RequiredArgsConstructor;
import org.example.reservationservice.client.HotelRestClient;
import org.example.reservationservice.client.PaymentRestClient; // 🔥 NOUVEL IMPORT
import org.example.reservationservice.Dto.ReservationRequestDTO;
import org.example.reservationservice.Dto.ReservationResponseDTO;
import org.example.reservationservice.Entity.Reservation;
import org.example.reservationservice.model.Chambre;
import org.example.reservationservice.model.Hotel;
import org.example.reservationservice.model.Paiement; // 🔥 NOUVEL IMPORT
import org.example.reservationservice.model.PaymentRequest; // 🔥 NOUVEL IMPORT
import org.example.reservationservice.Repository.ReservationRepository;
import org.springframework.stereotype.Service;

import java.time.temporal.ChronoUnit; // 🔥 NOUVEL IMPORT
import java.util.List;
import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final HotelRestClient hotelRestClient;
    private final PaymentRestClient paymentRestClient;

    // -------------------------------------------------
    // Création réservation
    // -------------------------------------------------
    public ReservationResponseDTO createReservation(ReservationRequestDTO request) {

        try {
            System.out.println("DEBUG: createReservation appelé pour chambreId=" + request.getChambreId());

            // Récupération chambre
            Chambre chambre = hotelRestClient.getChambreById(request.getChambreId());
            if (chambre == null)
                throw new RuntimeException("Chambre introuvable");

            System.out.println("DEBUG: Chambre récupérée: " + chambre);
            // Récupération DIRECTE de l'hôtel via l'ID (plus fiable que les liens HATEOAS)
            if (chambre.getHotelId() == null) {
                throw new RuntimeException("Chambre " + chambre.getId() + " n'a pas d'hotelId !");
            }
            Hotel hotel = hotelRestClient.getHotelById(chambre.getHotelId());
            if (hotel == null) {
                throw new RuntimeException("Hotel introuvable pour ID=" + chambre.getHotelId());
            }
            System.out.println("DEBUG: Hotel récupéré: " + hotel);

            // Création entité
            Reservation reservation = new Reservation();
            reservation.setClientName(request.getClientName());
            reservation.setDateDebut(request.getDateDebut());
            reservation.setDateFin(request.getDateFin());
            reservation.setChambreId(chambre.getId());
            reservation.setHotelId(hotel.getId());
            reservation.setStatus("EN_ATTENTE_PAIEMENT");

            System.out.println("DEBUG: Sauvegarde de la réservation...");

            Reservation saved = reservationRepository.save(reservation);

            // Calcul montant
            long jours = ChronoUnit.DAYS.between(request.getDateDebut(), request.getDateFin());
            double montant = (jours <= 0 ? 1 : jours) * chambre.getPrix();

            // Paiement
            PaymentRequest payment = new PaymentRequest();
            payment.setMontant(montant);
            payment.setMethode("CARTE_VISA");
            payment.setReservationId(saved.getId());

            System.out.println("DEBUG: Appel PaymentService...");
            Paiement p = paymentRestClient.processPayment(payment);

            saved.setStatus(p.getStatus().equals("VALIDE") ? "CONFIRMEE" : "PAIEMENT_REFUSE");
            reservationRepository.save(saved);

            return mapToResponse(saved, chambre, hotel);

        } catch (Exception e) {
            e.printStackTrace(); // Pour les logs serveur
            // Important : renvoyer l'erreur au client
            throw new org.springframework.web.server.ResponseStatusException(
                    org.springframework.http.HttpStatus.INTERNAL_SERVER_ERROR,
                    "ECHEC createReservation: " + e.getMessage());
        }
    }

    // -------------------------------------------------
    // GET ALL
    // -------------------------------------------------
    public List<ReservationResponseDTO> getAllReservations() {
        return reservationRepository.findAll()
                .stream()
                .map(this::mapToResponseWithFetch)
                .collect(Collectors.toList());
    }

    // -------------------------------------------------
    // HISTORIQUE
    // -------------------------------------------------
    public List<ReservationResponseDTO> getReservationsByClientName(String clientName) {
        return reservationRepository.findByClientNameIgnoreCase(clientName)
                .stream()
                .map(this::mapToResponseWithFetch)
                .collect(Collectors.toList());
    }

    // -------------------------------------------------
    // GET BY ID
    // -------------------------------------------------
    public ReservationResponseDTO getReservation(Long id) {
        Reservation reservation = reservationRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Reservation introuvable"));

        return mapToResponseWithFetch(reservation);
    }

    // -------------------------------------------------
    // UTILITAIRES
    // -------------------------------------------------
    private ReservationResponseDTO mapToResponseWithFetch(Reservation reservation) {
        Chambre chambre = null;
        Hotel hotel = null;

        try {
            if (reservation.getChambreId() != null) {
                chambre = hotelRestClient.getChambreById(reservation.getChambreId());
            }
        } catch (Exception e) {
            System.err.println("Erreur récupération Chambre ID " + reservation.getChambreId() + ": " + e.getMessage());
        }

        try {
            if (reservation.getHotelId() != null) {
                // 🔥 FIX: Utilisation directe de l'ID stocké au lieu des liens HATEOAS fragiles
                hotel = hotelRestClient.getHotelById(reservation.getHotelId());
            }
        } catch (Exception e) {
            System.err.println("Erreur récupération Hotel ID " + reservation.getHotelId() + ": " + e.getMessage());
        }

        return mapToResponse(reservation, chambre, hotel);
    }

    private ReservationResponseDTO mapToResponse(Reservation reservation,
            Chambre chambre,
            Hotel hotel) {

        ReservationResponseDTO dto = new ReservationResponseDTO();
        dto.setId(reservation.getId());
        dto.setClientName(reservation.getClientName());
        dto.setDateDebut(reservation.getDateDebut());
        dto.setDateFin(reservation.getDateFin());
        dto.setStatus(reservation.getStatus());
        dto.setChambreId(reservation.getChambreId());
        dto.setHotelId(reservation.getHotelId());
        dto.setChambre(chambre);
        dto.setHotel(hotel);

        return dto;
    }
}
