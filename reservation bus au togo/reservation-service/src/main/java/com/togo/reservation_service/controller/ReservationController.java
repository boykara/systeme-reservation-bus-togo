package com.togo.reservation_service.controller;

import com.togo.reservation_service.dto.DemandeReservation;
import com.togo.reservation_service.model.Reservation;
import com.togo.reservation_service.repository.ReservationRepository;
import com.togo.reservation_service.service.ReservationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/reservations")
@RequiredArgsConstructor
public class ReservationController {

    private final ReservationService reservationService;
    private final ReservationRepository reservationRepository;

    @PostMapping
    public Reservation creer(@RequestBody DemandeReservation demande) {
        return reservationService.creerReservation(demande);
    }

    @GetMapping("/existe/{id}")
    public boolean existe(@PathVariable String id) {
        return reservationRepository.existsById(id);
    }
}