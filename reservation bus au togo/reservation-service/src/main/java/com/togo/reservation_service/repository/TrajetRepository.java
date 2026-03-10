package com.togo.reservation_service.repository;

import com.togo.reservation_service.model.Trajet;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TrajetRepository extends JpaRepository<Trajet, String> {
}