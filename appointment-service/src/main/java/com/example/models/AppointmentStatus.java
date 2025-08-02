package com.example.models;

import com.example.exception.InvalidApplicationStatusException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum AppointmentStatus {
    PENDING,
    CONFIRMED,
    REJECTED,
    COMPLETED;

    @JsonCreator
    public static AppointmentStatus fromValue(String value) throws InvalidApplicationStatusException {
        if (value == null || value.isBlank()) {
            throw new InvalidApplicationStatusException("Status field is required");
        }
        for(AppointmentStatus status: AppointmentStatus.values()){
            if(status.name().equalsIgnoreCase(value)){
                return status;
            }
        }
        throw new InvalidApplicationStatusException("Invalid Status selected");
    }
    @JsonValue
    public String toValue(){
        return this.name();
    }
    }
