package org.example.controller;


import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/admin")

public class AdminController {


    @GetMapping("/ping")

    public String ping(){

        return "Только для администратора";

    }

}
