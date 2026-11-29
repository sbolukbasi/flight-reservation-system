package com.flightreservation.dto.response;

import java.math.BigDecimal;
import java.time.OffsetDateTime;

public class FlightResponse {

    private final Long id;
    private final String flightNumber;
    private final String departureAirportIataCode;
    private final String arrivalAirportIataCode;
    private final String aircraftModel;
    private final OffsetDateTime departureTime;
    private final OffsetDateTime arrivalTime;
    private final BigDecimal price;

    public FlightResponse(Long id, String flightNumber, String departureAirportIataCode, String arrivalAirportIataCode, String aircraftModel, OffsetDateTime departureTime, OffsetDateTime arrivalTime, BigDecimal price){
        this.id = id;
        this.flightNumber = flightNumber;
        this.departureAirportIataCode = departureAirportIataCode;
        this.arrivalAirportIataCode = arrivalAirportIataCode;
        this.aircraftModel = aircraftModel;
        this.departureTime = departureTime;
        this.arrivalTime = arrivalTime;
        this.price = price;
    }

    public Long getId() {
        return id;
    }

    public String getFlightNumber() {
        return flightNumber;
    }

    public String getDepartureAirportIataCode() {
        return departureAirportIataCode;
    }

    public String getArrivalAirportIataCode() {
        return arrivalAirportIataCode;
    }

    public String getAircraftModel() {
        return aircraftModel;
    }

    public OffsetDateTime getDepartureTime() {
        return departureTime;
    }

    public OffsetDateTime getArrivalTime() {
        return arrivalTime;
    }

    public BigDecimal getPrice() {
        return price;
    }
}
