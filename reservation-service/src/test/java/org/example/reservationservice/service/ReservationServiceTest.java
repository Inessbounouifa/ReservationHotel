package org.example.reservationservice.service;

import org.example.reservationservice.Dto.ReservationResponseDTO;
import org.example.reservationservice.Entity.Reservation;
import org.example.reservationservice.Repository.ReservationRepository;
import org.example.reservationservice.client.HotelRestClient;
import org.example.reservationservice.client.PaymentRestClient;
import org.example.reservationservice.model.Chambre;
import org.example.reservationservice.model.Hotel;
import org.junit.jupiter.api.Assertions;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;

import java.time.LocalDate;
import java.util.Collections;
import java.util.List;

import static org.mockito.ArgumentMatchers.anyLong;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class ReservationServiceTest {

    @Mock
    private ReservationRepository reservationRepository;
    @Mock
    private HotelRestClient hotelRestClient;
    @Mock
    private PaymentRestClient paymentRestClient;

    @InjectMocks
    private ReservationService reservationService;

    @Test
    void getAllReservations_shouldReturnMappedReservations() {
        // Arrange
        Reservation reservation = new Reservation();
        reservation.setId(1L);
        reservation.setChambreId(10L);
        reservation.setHotelId(20L);
        reservation.setClientName("John Doe");
        reservation.setDateDebut(LocalDate.now());
        reservation.setDateFin(LocalDate.now().plusDays(2));
        reservation.setStatus("CONFIRMEE");

        Chambre mockChambre = new Chambre();
        mockChambre.setId(10L);
        mockChambre.setPrix(100.0);

        Hotel mockHotel = new Hotel();
        mockHotel.setId(20L);
        mockHotel.setNom("Grand Hotel");

        when(reservationRepository.findAll()).thenReturn(Collections.singletonList(reservation));
        when(hotelRestClient.getChambreById(10L)).thenReturn(mockChambre);
        when(hotelRestClient.getHotelById(20L)).thenReturn(mockHotel);

        // Act
        List<ReservationResponseDTO> results = reservationService.getAllReservations();

        // Assert
        Assertions.assertNotNull(results);
        Assertions.assertEquals(1, results.size());

        ReservationResponseDTO dto = results.get(0);
        Assertions.assertEquals("John Doe", dto.getClientName());
        Assertions.assertEquals(10L, dto.getChambre().getId());
        Assertions.assertEquals("Grand Hotel", dto.getHotel().getNom());
    }
}
