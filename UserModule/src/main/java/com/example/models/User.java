package com.example.models;

import com.example.Enums.Gender;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;
import org.springframework.context.annotation.Primary;

import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class User {
    private String name;
    private String email;
    private String phoneNo;
    private Integer age;
    private Gender gender;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
    public User(String name, String email, String phoneNo, Integer age, Gender gender){
        this.name = name;
        this.email = email;
        this.phoneNo = phoneNo;
        this.age = age;
        this.gender = gender;
    }
}
