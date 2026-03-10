package com.togo.paiement_service.dto;

import lombok.Data;

@Data
public class DemandePaiement {
    private String reservationId;
    private String utilisateurId;
    private int montantFcfa;
}