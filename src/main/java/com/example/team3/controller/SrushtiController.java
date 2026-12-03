
package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class SrushtiController {

    @GetMapping("/Srushti")
    public String home() {
        return "Welcome to Srushti Team 3 Application";
    }
}
