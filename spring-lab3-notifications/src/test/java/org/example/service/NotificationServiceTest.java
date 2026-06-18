package org.example.service;

import org.example.model.dto.NotificationDto;
import org.example.model.entity.Notification;
import org.example.model.entity.User;
import org.example.model.enums.NotificationChannel;
import org.example.repository.NotificationRepository;
import org.example.repository.UserRepository;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.example.service.NotificationManager;

import java.util.Optional;

import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.when;

@ExtendWith(MockitoExtension.class)
class NotificationServiceTest {

    @Mock
    private NotificationRepository notificationRepository;

    @Mock
    private UserRepository userRepository;

    @InjectMocks
    private NotificationManager notificationService;

    @Test
    void shouldCreateNotification() {

        User user = new User();
        user.setId(1L);

        Notification savedNotification = new Notification();
        savedNotification.setTitle("Напоминание");
        savedNotification.setRecipient(user);
        savedNotification.setChannel(NotificationChannel.EMAIL);

        NotificationDto dto = NotificationDto.builder()
                .title("Напоминание")
                .message("Сообщение")
                .channel(NotificationChannel.EMAIL)
                .recipientId(1L)
                .build();

        userRepository.findById(1L);
                Optional.of(user);

        notificationRepository.save(any(Notification.class));

        Notification result =
                notificationService.createNotification(dto);

        assertNotNull(result);
        assertEquals(
                "Напоминание",
                result.getTitle()
        );
    }
}