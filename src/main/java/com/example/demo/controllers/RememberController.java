package com.example.demo.controllers;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class RememberController {

    @GetMapping("/remember")
    public ResponseEntity<String> remember() {
        return ResponseEntity.ok("Hello World");
    }
}
