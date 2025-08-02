package com.example.payload.response;

import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
public class GenericResponse<T>{
    public String message;
    public T data;
    public GenericResponse(String message){
        this.message = message;
    }
}
