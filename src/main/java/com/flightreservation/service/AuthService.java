package com.flightreservation.service;

import com.flightreservation.dto.request.LoginRequest;
import com.flightreservation.dto.request.RegisterRequest;
import com.flightreservation.entity.User;
import com.flightreservation.exception.BusinessException;
import com.flightreservation.repository.UserRepository;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class AuthService {

    private final UserRepository userRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthService(UserRepository userRepository, PasswordEncoder passwordEncoder, JwtService jwtService){
        this.userRepository = userRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    // Registers a new user account.
    @Transactional
    public void registerUser(RegisterRequest request){

        // Check whether the email is already registered.
        if (userRepository.existsByEmail(request.getEmail())) {
            throw new BusinessException("Email is already registered.");
        }

        // Hash the user's password before storing it.
        String passwordHash = passwordEncoder.encode(request.getPassword());

        // Create a new user.
        // Default role is USER .
        User user = new User(request.getEmail(), passwordHash);

        // Save the new user to the database.
        userRepository.save(user);
    }

    @Transactional(readOnly = true)
    public String loginUser(LoginRequest request){

        // Find the user by email.
        User user = userRepository.findByEmail(request.getEmail()).orElseThrow(
                () -> new BadCredentialsException("Invalid email or password.")
        );

        // Verify the password.
        if (!passwordEncoder.matches(request.getPassword(), user.getPasswordHash())){
            throw new BadCredentialsException("Invalid email or password.");
        }

        // Generate and return a JWT for the authenticated user.
        return jwtService.generateToken(user);
    }

}