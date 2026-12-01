package com.flightreservation.service;

import com.flightreservation.dto.request.PassengerCreateRequest;
import com.flightreservation.dto.request.PassengerUpdateRequest;
import com.flightreservation.entity.Passenger;
import com.flightreservation.entity.User;
import com.flightreservation.exception.ConflictException;
import com.flightreservation.exception.ResourceNotFoundException;
import com.flightreservation.repository.PassengerRepository;
import com.flightreservation.repository.UserRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
public class PassengerService {

    private final PassengerRepository passengerRepository;
    private final UserRepository userRepository;

    public PassengerService(PassengerRepository passengerRepository, UserRepository userRepository){
        this.passengerRepository = passengerRepository;
        this.userRepository = userRepository;
    }

    // Creates a passenger profile for a user if one does not already exist.
    @Transactional
    public Passenger createPassenger(Long userId, PassengerCreateRequest request){
        // Find the user who will own the passenger profile.
        User user = userRepository.findById(userId).orElseThrow(
                () -> new ResourceNotFoundException("User not found.")
        );

        // Check if the user already has a passenger profile.
        if (passengerRepository.existsByUser_Id(userId)){
            throw new ConflictException("Passenger profile already exists.");
        }

        // Create a passenger linked to the existing user.
        Passenger passenger = new Passenger(user, request.getFirstName(), request.getLastName());

        // Save and return the new passenger profile.
        return passengerRepository.save(passenger);
    }

    // Retrieves the passenger profile belonging to the specified user.
    @Transactional(readOnly = true)
    public Passenger getPassenger(Long userId){
        // Find the passenger profile belonging to the user.
        return passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );
    }

    // Updates the passenger profile belonging to the specified user.
    @Transactional
    public Passenger updatePassenger(Long userId, PassengerUpdateRequest request){

        // Find the passenger profile belonging to the user.
        Passenger passenger = passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );

        // Update the passenger's personal information.
        passenger.setFirstName(request.getFirstName());
        passenger.setLastName(request.getLastName());

        // Return the updated passenger profile.
        return passenger;
    }
}