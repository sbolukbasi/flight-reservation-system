package com.flightreservation.exception;

public class ConflictException extends BusinessException{

    // Represents a business rule violation caused by the current state of a resource.
    public ConflictException(String message){
        super(message);
    }
}
