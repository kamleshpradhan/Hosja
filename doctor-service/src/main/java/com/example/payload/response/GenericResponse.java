package com.example.payload.response;
import lombok.*;

@Getter
@Setter
@AllArgsConstructor
@NoArgsConstructor
public class GenericResponse <T>{
    private String message;
    private T data;
    public GenericResponse(String message){
        this.message = message;
    }

}
