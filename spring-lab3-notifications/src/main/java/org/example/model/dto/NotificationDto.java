package org.example.model.dto;

import lombok.*;
import org.example.model.enums.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class NotificationDto {

    private String title;

    private String message;

    private NotificationChannel channel;

    private NotificationStatus status;

    private Long recipientId;

}