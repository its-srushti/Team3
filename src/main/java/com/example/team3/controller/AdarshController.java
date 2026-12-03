package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class AdarshController {

    @GetMapping("/Adarsh")
    public String home() {
        return "Welcome Adarsh Team 3 Application";
    }
}