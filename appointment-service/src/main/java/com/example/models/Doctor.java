package com.example.models;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class Doctor {
    private String id;
    private String firstName;
    private String lastName;
    private String email;
    private String phone;
    private String speciality;
    private Integer experience;
    private String status;
    public Doctor(String firstName, String lastName,String email, String phone, String speciality,Integer experience,String status){
        this.firstName = firstName;
        this.lastName = lastName;
        this.email = email;
        this.phone = phone;
        this.speciality = speciality;
        this.experience = experience;
        this.status = status;
    }
}
