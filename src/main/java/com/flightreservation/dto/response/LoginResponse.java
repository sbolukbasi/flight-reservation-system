package com.flightreservation.dto.response;

// Represents the response returned after a successful login.
public class LoginResponse {

    // Stores the JWT access token used for subsequent authenticated requests.
    private final String accessToken;

    public LoginResponse(String accessToken) {
        this.accessToken = accessToken;
    }

    public String getAccessToken() {
        return accessToken;
    }
}
