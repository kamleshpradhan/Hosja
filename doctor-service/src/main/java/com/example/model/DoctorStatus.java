package com.example.model;

import com.example.exception.InvalidDoctorStatusException;
import com.fasterxml.jackson.annotation.JsonCreator;
import com.fasterxml.jackson.annotation.JsonValue;

public enum DoctorStatus {
    AVAILABLE,
    NOT_AVAILABLE,
    DISABLED;

    @JsonCreator
    public static DoctorStatus fromValue(String value) throws InvalidDoctorStatusException{
        if(value == null || value.isBlank()){
            throw new InvalidDoctorStatusException("Status field is required");
        }
        for(DoctorStatus status: DoctorStatus.values()){
            if(status.name().equalsIgnoreCase(value)){
                return status;
            }
        }
        throw new InvalidDoctorStatusException("Invalid doctor status " + value);
    }

    @JsonValue
    public String toValue(){
        return this.name();
    }
}
