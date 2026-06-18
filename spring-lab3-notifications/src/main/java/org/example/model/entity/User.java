package org.example.model.entity;

import jakarta.persistence.*;
import lombok.*;
import org.example.model.enums.Role;

import java.time.LocalDateTime;
import java.util.List;

@Entity
@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

@Table(name="users")
public class User {

    @Id
    @GeneratedValue(strategy=GenerationType.IDENTITY)
    private Long id;

    private String name;

    private String email;

    private String phone;

    private String deviceToken;

    private String telegramChatId;

    private LocalDateTime createdAt;

    @OneToMany(mappedBy="recipient")
    private List<Notification> notifications;

    @Enumerated(EnumType.STRING)
    private Role role;

    private String password;

}