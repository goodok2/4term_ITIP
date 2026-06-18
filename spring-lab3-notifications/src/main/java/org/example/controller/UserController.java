package org.example.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.model.dto.UserDto;
import org.example.service.UserService;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/users")

@RequiredArgsConstructor

public class UserController {

    private final UserService userService;

    @PostMapping("/add")
    public Object create(
            @RequestBody @Valid UserDto dto){

        return userService.createUser(dto);

    }

    @GetMapping("/all")
    public Object all(){

        return userService.getAllUsers();

    }

}