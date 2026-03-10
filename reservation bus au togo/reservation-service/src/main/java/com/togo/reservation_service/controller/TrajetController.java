package com.togo.reservation_service.controller;

import com.togo.reservation_service.model.Trajet;
import com.togo.reservation_service.repository.TrajetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/trajets")
@RequiredArgsConstructor
public class TrajetController {

    private final TrajetRepository trajetRepository;

    @PostMapping
    public Trajet creer(@RequestBody Trajet trajet) {
        return trajetRepository.save(trajet);
    }
}