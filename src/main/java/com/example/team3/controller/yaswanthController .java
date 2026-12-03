package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class yaswanthController {

    @GetMapping("/Yaswanth")
    public String home() {
        return "Welcome Yaswanth Team 3 Application doomsday";
    }
}