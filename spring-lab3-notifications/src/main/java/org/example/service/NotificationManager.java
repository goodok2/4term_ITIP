package org.example.service;

import org.example.model.dto.NotificationDto;
import org.example.model.entity.Notification;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class NotificationManager {

    private final List<MessageService> services;

    public NotificationManager(List<MessageService> services) {
        this.services = services;
    }

    public void notify(String message, String recipient) {

        if (services == null) {
            return;
        }

        services.forEach(s -> s.sendMessage(message, recipient));
    }

    public Notification createNotification(NotificationDto dto) {

        notify(dto.getMessage(), String.valueOf(dto.getRecipientId()));

        return Notification.builder()
                .title(dto.getTitle())
                .message(dto.getMessage())
                .channel(dto.getChannel())
                .status(dto.getStatus())
                .build();
    }
}