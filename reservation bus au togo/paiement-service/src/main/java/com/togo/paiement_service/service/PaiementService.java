package com.togo.paiement_service.service;

import com.togo.paiement_service.client.ReservationClient;
import com.togo.paiement_service.dto.DemandePaiement;
import com.togo.paiement_service.model.Paiement;
import com.togo.paiement_service.repository.PaiementRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PaiementService {

    private final PaiementRepository paiementRepository;
    private final ReservationClient reservationClient;

    public Paiement effectuerPaiement(DemandePaiement demande) {
        if (!reservationClient.reservationExiste(demande.getReservationId())) {
            throw new RuntimeException("Reservation introuvable");
        }

        Paiement paiement = new Paiement();
        paiement.setReservationId(demande.getReservationId());
        paiement.setUtilisateurId(demande.getUtilisateurId());
        paiement.setMontantFcfa(demande.getMontantFcfa());
        paiement.setStatut("PAYE");

        return paiementRepository.save(paiement);
    }
}