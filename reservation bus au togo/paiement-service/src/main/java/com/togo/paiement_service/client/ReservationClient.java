package com.togo.paiement_service.client;

import org.springframework.stereotype.Service;
import org.springframework.web.client.RestTemplate;

@Service
public class ReservationClient {

    private final RestTemplate restTemplate = new RestTemplate();

    public boolean reservationExiste(String reservationId) {
        String url = "http://localhost:8082/api/reservations/existe/" + reservationId;
        Boolean reponse = restTemplate.getForObject(url, Boolean.class);
        return Boolean.TRUE.equals(reponse);
    }
}