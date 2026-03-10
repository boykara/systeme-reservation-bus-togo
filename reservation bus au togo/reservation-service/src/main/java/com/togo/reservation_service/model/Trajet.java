package com.togo.reservation_service.model;

import jakarta.persistence.*;
import lombok.Data;

@Entity
@Data
public class Trajet {

    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private String id;

    private String villeDepart;
    private String villeArrivee;
    private String dateDepart;
    private int nombreSiegesTotal;
    private int prixFcfa;
}