
package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class PratikController {

   

    @GetMapping("/Pratik")
    public String home() {
        return "Welcome to Pratik Team 3 Application";

    }
}
