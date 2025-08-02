package com.example.payload.response;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.Getter;
import lombok.NoArgsConstructor;

@NoArgsConstructor
@Data
public class GenericResponse<T> {
    private String message;
    private T data;
    public GenericResponse(String message){
        this.message = message;
    }
    public GenericResponse(String message, T data){
        this.message = message;
        this.data = data;
    }
    public T getData(){
        return  data;
    }
}
