package com.flightreservation.controller;

import com.flightreservation.dto.request.LoginRequest;
import com.flightreservation.dto.request.RegisterRequest;
import com.flightreservation.dto.response.LoginResponse;
import com.flightreservation.service.AuthService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;

// Handles HTTP requests related to user registration and login.
@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private  final AuthService authService;

    public AuthController(AuthService authService) {
        this.authService = authService;
    }

    // Registers a new user account.
    @PostMapping("/register")
    @ResponseStatus(HttpStatus.CREATED)
    public void registerUser(@Valid @RequestBody RegisterRequest request){
        authService.registerUser(request);
    }

    // Authenticates a user and returns a JWT access token.
    @PostMapping("/login")
    public LoginResponse loginUser(@Valid @RequestBody LoginRequest request){

        // Authenticate the user and generate an access token.
         String accessToken = authService.loginUser(request);

        // Return the access token in a response DTO.
         return new LoginResponse(accessToken);
    }

}
