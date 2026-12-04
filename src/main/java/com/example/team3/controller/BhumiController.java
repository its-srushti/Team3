
package com.example.team3.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class BhumiController {

    @GetMapping("/Bhumi")
    public String home() {
        return "Hello,I am Bhumi Welcome to Team 3 Application";
    }
}
