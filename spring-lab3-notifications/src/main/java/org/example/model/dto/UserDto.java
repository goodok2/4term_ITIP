package org.example.model.dto;

import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import lombok.*;

@Getter
@Setter
@Builder
@NoArgsConstructor
@AllArgsConstructor

public class UserDto {

    @NotBlank
    private String name;

    @Email
    private String email;

    private String phone;

    private String deviceToken;

    private String telegramChatId;

}