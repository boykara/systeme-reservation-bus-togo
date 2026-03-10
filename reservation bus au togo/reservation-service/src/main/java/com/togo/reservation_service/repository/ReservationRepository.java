package com.togo.reservation_service.repository;

import com.togo.reservation_service.model.Reservation;
import org.springframework.data.jpa.repository.JpaRepository;

public interface ReservationRepository extends JpaRepository<Reservation, String> {

    boolean existsByTrajetIdAndNumeroSiege(String trajetId, int numeroSiege);
}