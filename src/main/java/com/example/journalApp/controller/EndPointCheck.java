package com.example.journalApp.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class EndPointCheck {
    @GetMapping("/endpoint-check")
    public String endpointCheck(){
        return "OK";
    }
}
