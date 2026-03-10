package com.togo.reservation_service.dto;

import lombok.Data;

@Data
public class DemandeReservation {
    private String utilisateurId;
    private String trajetId;
    private int numeroSiege;
}