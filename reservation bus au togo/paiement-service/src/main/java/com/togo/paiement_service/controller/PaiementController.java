package com.togo.paiement_service.controller;

import com.togo.paiement_service.dto.DemandePaiement;
import com.togo.paiement_service.model.Paiement;
import com.togo.paiement_service.service.PaiementService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/paiements")
@RequiredArgsConstructor
public class PaiementController {

    private final PaiementService paiementService;

    @PostMapping
    public Paiement payer(@RequestBody DemandePaiement demande) {
        return paiementService.effectuerPaiement(demande);
    }
}