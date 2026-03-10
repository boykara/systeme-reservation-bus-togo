package com.togo.paiement_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Paiement {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String reservationId;
    private String utilisateurId;
    private int montantFcfa;
    private String statut;
}