package com.flightreservation.service;

import com.flightreservation.dto.request.BookingCreateRequest;
import com.flightreservation.entity.Booking;
import com.flightreservation.entity.Flight;
import com.flightreservation.entity.FlightSeat;
import com.flightreservation.entity.Passenger;
import com.flightreservation.exception.BusinessException;
import com.flightreservation.exception.ResourceNotFoundException;
import com.flightreservation.repository.BookingRepository;
import com.flightreservation.repository.FlightSeatRepository;
import com.flightreservation.repository.PassengerRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.OffsetDateTime;
import java.util.List;

@Service
public class BookingService {

    private final PassengerRepository passengerRepository;
    private final FlightSeatRepository flightSeatRepository;
    private final BookingRepository bookingRepository;

    public BookingService(PassengerRepository passengerRepository, FlightSeatRepository flightSeatRepository, BookingRepository bookingRepository){
        this.passengerRepository = passengerRepository;
        this.flightSeatRepository = flightSeatRepository;
        this.bookingRepository = bookingRepository;
    }

    // Creates a booking for the user's passenger profile after validating the selected seat and flight.
    @Transactional
    public Booking createBooking(Long userId, BookingCreateRequest request){

        // Retrieve the passenger profile linked to this user.
        // A booking must be associated with a passenger, and users can only book for their own profile.
        Passenger passenger = passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );

        // Retrieve the seat selected by the user.
        FlightSeat flightSeat = flightSeatRepository.findById(request.getFlightSeatId()).orElseThrow(
                () -> new ResourceNotFoundException("Flight seat not found.")
        );

        // Get the flight associated with the selected seat.
        // FlightSeat already has a relationship with Flight, so no separate repository query is needed.
        Flight flight = flightSeat.getFlight();

        // Prevent bookings for flights that have already departed or are departing now.
        if (!flight.getDepartureTime().isAfter(OffsetDateTime.now())){
            throw new BusinessException("Cannot book a flight that has already departed.");
        }

        // Check whether the selected flight seat already has a booking with a status other than CANCELLED.
        // Bookings with CONFIRMED or COMPLETED status are considered unavailable, so a new booking must be rejected.
        // If all existing bookings for this seat are CANCELLED, the seat can be booked again.
        if (bookingRepository.existsByFlightSeat_IdAndStatusNot(flightSeat.getId(), "CANCELLED")){
            throw new BusinessException("Flight seat is already booked.");
        }

        // Create a booking using the passenger, selected seat, and current flight price.
        // The original booking price even if the flight price changes later.
        Booking booking = new Booking(passenger, flightSeat, flight.getPrice());

        return bookingRepository.save(booking);
    }

    // Retrieves all bookings associated with the specified user's passenger profile.
    @Transactional(readOnly = true)
    public List<Booking> getBookingsForPassenger(Long userId){

        Passenger passenger = passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );

        // Retrieve all bookings belonging to this passenger.
        return bookingRepository.findByPassenger_Id(passenger.getId());
    }

    // Retrieves a specific booking only if it belongs to the user's passenger profile.
    @Transactional(readOnly = true)
    public Booking getBookingForPassenger(Long userId, Long bookingId){

        Passenger passenger = passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );

        // Retrieve the requested booking by its ID.
        Booking booking = bookingRepository.findByIdAndPassenger_Id(bookingId, passenger.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Booking not found.")
        );

        return booking;
    }

    // Cancels a booking only if it belongs to the user and the flight has not departed.
    @Transactional
    public Booking cancelBooking(Long userId, Long bookingId){

        Passenger passenger = passengerRepository.findByUser_Id(userId).orElseThrow(
                () -> new ResourceNotFoundException("Passenger profile not found.")
        );

        // Retrieve the booking only if it belongs to the user's passenger profile.
        Booking booking = bookingRepository.findByIdAndPassenger_Id(bookingId, passenger.getId()).orElseThrow(
                () -> new ResourceNotFoundException("Booking not found.")
        );

        // Only confirmed bookings can be cancelled.
        if (!"CONFIRMED".equals(booking.getStatus())){
            throw new BusinessException("Only confirmed bookings can be cancelled.");
        }

        // Allow cancellation only before the flight departure time.
        if (!booking.getFlightSeat().getFlight().getDepartureTime().isAfter(OffsetDateTime.now())){
            throw new BusinessException("A booking can only be cancelled before the flight departs.");
        }

        // Change the booking status to CANCELLED.
        booking.setStatus("CANCELLED");

        return booking;
    }
}
