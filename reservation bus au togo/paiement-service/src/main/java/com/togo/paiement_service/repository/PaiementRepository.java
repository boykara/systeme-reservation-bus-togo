package com.togo.paiement_service.repository;

import com.togo.paiement_service.model.Paiement;
import org.springframework.data.jpa.repository.JpaRepository;

public interface PaiementRepository extends JpaRepository<Paiement, String> {
}