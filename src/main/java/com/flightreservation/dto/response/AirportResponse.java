package com.flightreservation.dto.response;

// Represents the airport information returned by the API.
public class AirportResponse {

    private final String iataCode;
    private final String name;
    private final String city;
    private final String country;

    public AirportResponse(String iataCode, String name, String city, String country){
        this.iataCode = iataCode;
        this.name = name;
        this.city = city;
        this.country = country;
    }

    public String getIataCode() {
        return iataCode;
    }

    public String getName() {
        return name;
    }

    public String getCity() {
        return city;
    }

    public String getCountry() {
        return country;
    }
}
