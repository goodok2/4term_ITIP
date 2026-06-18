package org.example.controller;

import jakarta.validation.Valid;

import lombok.RequiredArgsConstructor;

import org.example.model.dto.*;

import org.example.model.entity.User;

import org.example.model.enums.Role;

import org.example.repository.UserRepository;

import org.example.security.JwtService;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;

import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;

@RestController
@RequestMapping("/auth")

@RequiredArgsConstructor

public class AuthController {

    private final JwtService jwtService;

    private final AuthenticationManager
            authenticationManager;

    @PostMapping("/login")
    public String login(
            @RequestBody
            @Valid
            LoginRequest request){

        authenticationManager
                .authenticate(

                        new UsernamePasswordAuthenticationToken(

                                request.getEmail(),

                                request.getPassword()

                        )

                );

        return jwtService.generateToken(
                request.getEmail()
        );

    }

    private final UserRepository userRepository;

    private final PasswordEncoder encoder;

    @PostMapping("/register")

    public String register(

            @RequestBody
            @Valid
            RegisterRequest request){

        User user=User.builder()

                .name(request.getName())

                .email(request.getEmail())

                .password(
                        encoder.encode(
                                request.getPassword()
                        )
                )

                .role(Role.ROLE_USER)

                .createdAt(
                        LocalDateTime.now()
                )

                .build();

        if(userRepository
                .findByEmail(request.getEmail())
                .isPresent()){

            throw new RuntimeException(
                    "Email уже существует"
            );

        }

        userRepository.save(user);

        return "Пользователь создан";

    }
    @PostMapping("/register-admin")
    public String registerAdmin(
            @RequestBody @Valid RegisterRequest request){

        User user = User.builder()
                .name(request.getName())
                .email(request.getEmail())
                .password(
                        encoder.encode(
                                request.getPassword()
                        )
                )
                .role(Role.ROLE_ADMIN)
                .createdAt(LocalDateTime.now())
                .build();

        userRepository.save(user);

        return "Администратор создан";
    }

}