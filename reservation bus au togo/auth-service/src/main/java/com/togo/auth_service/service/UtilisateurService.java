package com.togo.auth_service.service;

import com.togo.auth_service.model.Utilisateur;
import com.togo.auth_service.repository.UtilisateurRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class UtilisateurService {

    private final UtilisateurRepository utilisateurRepository;

    public Utilisateur creerUtilisateur(Utilisateur utilisateur) {
        return utilisateurRepository.save(utilisateur);
    }

    public boolean utilisateurExiste(String id) {
        return utilisateurRepository.existsById(id);
    }
}