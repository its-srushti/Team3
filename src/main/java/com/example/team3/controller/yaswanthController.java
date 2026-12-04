package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class yaswanthController {

    @GetMapping("/yaswanth")
    public String home() {
        return "Welcome to yaswanth.. Team 3 Application";
    }
}