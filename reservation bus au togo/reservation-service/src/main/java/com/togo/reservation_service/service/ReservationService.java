package com.togo.reservation_service.service;

import com.togo.reservation_service.client.AuthClient;
import com.togo.reservation_service.dto.DemandeReservation;
import com.togo.reservation_service.model.Reservation;
import com.togo.reservation_service.model.Trajet;
import com.togo.reservation_service.repository.ReservationRepository;
import com.togo.reservation_service.repository.TrajetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ReservationService {

    private final ReservationRepository reservationRepository;
    private final TrajetRepository trajetRepository;
    private final AuthClient authClient;

    public Reservation creerReservation(DemandeReservation demande) {
        if (!authClient.utilisateurExiste(demande.getUtilisateurId())) {
            throw new RuntimeException("Utilisateur introuvable");
        }

        Trajet trajet = trajetRepository.findById(demande.getTrajetId())
                .orElseThrow(() -> new RuntimeException("Trajet introuvable"));

        if (demande.getNumeroSiege() > trajet.getNombreSiegesTotal()) {
            throw new RuntimeException("Numero de siège invalide");
        }

        boolean siegeOccupe = reservationRepository
                .existsByTrajetIdAndNumeroSiege(
                        demande.getTrajetId(),
                        demande.getNumeroSiege()
                );

        if (siegeOccupe) {
            throw new RuntimeException("Siège déjà réservé");
        }

        Reservation reservation = new Reservation();
        reservation.setUtilisateurId(demande.getUtilisateurId());
        reservation.setTrajetId(demande.getTrajetId());
        reservation.setNumeroSiege(demande.getNumeroSiege());
        reservation.setStatut("EN_ATTENTE");

        return reservationRepository.save(reservation);
    }
}