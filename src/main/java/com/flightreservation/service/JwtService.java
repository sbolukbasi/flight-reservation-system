package com.flightreservation.service;

import com.flightreservation.entity.User;
import org.springframework.security.oauth2.jose.jws.MacAlgorithm;
import org.springframework.security.oauth2.jwt.JwsHeader;
import org.springframework.security.oauth2.jwt.JwtClaimsSet;
import org.springframework.security.oauth2.jwt.JwtEncoder;
import org.springframework.security.oauth2.jwt.JwtEncoderParameters;
import org.springframework.stereotype.Service;

import java.time.Instant;

@Service
public class JwtService {

    private final JwtEncoder jwtEncoder;

    public JwtService(JwtEncoder jwtEncoder){
        this.jwtEncoder = jwtEncoder;
    }

    // Generates a JWT for the authenticated user.
    public String generateToken(User user){

        // Get the time the token was created.
        Instant now = Instant.now();

        // Define the information to include in the JWT payload.
        JwtClaimsSet claims = JwtClaimsSet.builder().subject(user.getId().toString()).issuedAt(now).expiresAt(now.plusSeconds(3600)).claim("role", user.getRole()).build();

        // Define the JWT signing algorithm.(header)
        JwsHeader header = JwsHeader.with(MacAlgorithm.HS256).build();

        // Combine the header and payload for encoding.
        JwtEncoderParameters parameters = JwtEncoderParameters.from(header, claims);

        // Generate and return the signed JWT as a string.
        return jwtEncoder.encode(parameters).getTokenValue();
    }
}
