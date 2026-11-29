package com.flightreservation.controller;

import com.flightreservation.dto.response.FlightResponse;
import com.flightreservation.entity.Flight;
import com.flightreservation.service.FlightService;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.time.OffsetDateTime;
import java.util.List;

@RestController
@RequestMapping("/api/flights")
public class FlightController {

    private final FlightService flightService;

    public FlightController(FlightService flightService){
        this.flightService = flightService;
    }


    // Retrieves the details of a flight by its ID.
    @GetMapping("/{flightId}")
    public FlightResponse getFlightById(@PathVariable Long flightId){

        // Retrieve the requested flight from the service layer.
        Flight flight = flightService.getFlightById(flightId);

        // Convert the Flight entity into a response DTO.
        return new FlightResponse(flight.getId(), flight.getFlightNumber(), flight.getDepartureAirport().getIataCode(), flight.getArrivalAirport().getIataCode(), flight.getAircraftModel(), flight.getDepartureTime(), flight.getArrivalTime(), flight.getPrice());
    }

    // Searches for flights based on departure airport, arrival airport, and departure date.
    @GetMapping
    public List<FlightResponse> searchFlights(@RequestParam("departureIataCode") String departureIataCode, @RequestParam("arrivalIataCode") String arrivalIataCode, @RequestParam("departureDate") LocalDate departureDate){

        return flightService.searchFlights(departureIataCode, arrivalIataCode, departureDate);
    }
}
