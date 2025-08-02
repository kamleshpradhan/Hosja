package com.example.exception;

public class InvalidDoctorStatusException extends Exception{
    public InvalidDoctorStatusException(String message){
        super(message);
    }
}
