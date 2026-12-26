package com.example.TrailProject.Controller;

import io.swagger.v3.oas.annotations.Hidden;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;

@RestController
public class ApplicationController {

    // Redirect the application root to Swagger UI.
    @Hidden
    @GetMapping("/")
    public ResponseEntity<Void> home() {
        return ResponseEntity.status(HttpStatus.FOUND)
                .location(URI.create("/swagger-ui/index.html"))
                .build();
    }

    // Lightweight health/message endpoint used by the hosting platform.
    @Hidden
    @GetMapping("/fetch")
    public String welcome() {
        return "Hello from Springboot application";
    }
}
