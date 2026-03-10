package com.togo.notification_service.service;

import com.togo.notification_service.dto.DemandeNotification;
import com.togo.notification_service.model.Notification;
import com.togo.notification_service.repository.NotificationRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class NotificationService {

    private final NotificationRepository notificationRepository;

    public Notification envoyerNotification(DemandeNotification demande) {
        Notification notification = new Notification();
        notification.setUtilisateurId(demande.getUtilisateurId());
        notification.setMessage(demande.getMessage());
        notification.setStatut("ENVOYE");

        return notificationRepository.save(notification);
    }
}