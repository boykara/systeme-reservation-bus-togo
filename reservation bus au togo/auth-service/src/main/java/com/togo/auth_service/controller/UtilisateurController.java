package com.togo.auth_service.controller;

import com.togo.auth_service.model.Utilisateur;
import com.togo.auth_service.service.UtilisateurService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/utilisateurs")
@RequiredArgsConstructor
public class UtilisateurController {

    private final UtilisateurService utilisateurService;

    @PostMapping
    public Utilisateur creer(@RequestBody Utilisateur utilisateur) {
        return utilisateurService.creerUtilisateur(utilisateur);
    }

    @GetMapping("/existe/{id}")
    public boolean existe(@PathVariable String id) {
        return utilisateurService.utilisateurExiste(id);
    }
}