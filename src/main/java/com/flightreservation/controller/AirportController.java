package com.flightreservation.controller;

import com.flightreservation.dto.response.AirportResponse;
import com.flightreservation.dto.response.FlightResponse;
import com.flightreservation.entity.Airport;
import com.flightreservation.entity.Flight;
import com.flightreservation.service.AirportService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.ArrayList;
import java.util.List;

@RestController
@RequestMapping("/api/airports")
public class AirportController {

    private final AirportService airportService;

    public AirportController(AirportService airportService){
        this.airportService = airportService;
    }

    // Returns all airports as response DTOs
    @GetMapping
    public List<AirportResponse> getAllAirports(){

        // Retrieve all airports from the service layer.
        List<Airport> airports = airportService.getAllAirports();

        // Create an empty list to store the converted airport responses.
        List<AirportResponse> airportResponses = new ArrayList<>();

        // Convert each Airport entity into an AirportResponse object.
        for (Airport airport : airports){
            AirportResponse airportResponse = new AirportResponse(airport.getIataCode(), airport.getName(), airport.getCity(), airport.getCountry());
            airportResponses.add(airportResponse);
        }

        // Return List of airport responses
        return airportResponses;
    }

    // Retrieves an airport by its IATA code and returns it as a response DTO.
    @GetMapping("/{iataCode}")
    public AirportResponse getAirportByIataCode(@PathVariable String iataCode){

        // Retrieve the airport from the service layer.
        Airport airport = airportService.getAirportByIataCode(iataCode);

        // Convert the Airport entity into a response DTO.
        return new AirportResponse(airport.getIataCode(), airport.getName(), airport.getCity(), airport.getCountry());
    }
}
