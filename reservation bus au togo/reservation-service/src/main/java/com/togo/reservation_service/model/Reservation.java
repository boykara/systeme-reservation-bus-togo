package com.togo.reservation_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
@Table(uniqueConstraints = {
    @UniqueConstraint(columnNames = {"trajetId", "numeroSiege"})
})
public class Reservation {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String utilisateurId;
    private String trajetId;
    private int numeroSiege;
    private String statut;
}