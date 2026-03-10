package com.togo.notification_service.controller;

import com.togo.notification_service.dto.DemandeNotification;
import com.togo.notification_service.model.Notification;
import com.togo.notification_service.service.NotificationService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/notifications")
@RequiredArgsConstructor
public class NotificationController {

    private final NotificationService notificationService;

    @PostMapping
    public Notification envoyer(@RequestBody DemandeNotification demande) {
        return notificationService.envoyerNotification(demande);
    }
}