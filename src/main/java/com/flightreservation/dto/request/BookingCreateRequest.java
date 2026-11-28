package com.flightreservation.dto.request;

import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;

public class BookingCreateRequest {

    // The ID of the selected FlightSeat record, not the seat number.
    @NotNull
    @Positive
    private Long flightSeatId;

    public Long getFlightSeatId() {
        return flightSeatId;
    }

    public void setFlightSeatId(Long flightSeatId) {
        this.flightSeatId = flightSeatId;
    }
}
