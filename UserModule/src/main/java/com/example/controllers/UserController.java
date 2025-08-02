package com.example.controllers;

import com.example.models.User;
import com.example.payload.request.UserPayload;
import com.example.payload.response.GenericResponse;
import com.example.services.UserService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Optional;


@RestController
@RequestMapping("/user")
public class UserController {
    @Autowired
    UserService userService;

    @GetMapping("/test")
    public String testRoute(){
        return "This is the test route";
    }

    @GetMapping("/{patientId}")
    public ResponseEntity<?> getPatientById(@PathVariable String patientId){
        try{
            Optional<User> user =  userService.getUserById(patientId);
            return ResponseEntity.status(201).body(new GenericResponse<>("User found",user));
        }catch (Exception ex){
            return ResponseEntity.status(404).body(new GenericResponse<>("User not found"));
        }
    }
    @GetMapping("/all")
    public List<User> getAllUsers(){
        return userService.getAll();
    }

    @PostMapping("/add")
    public ResponseEntity<?> addUser(@RequestBody User userData){
        try {
            User user = userService.addUser(userData);
            return ResponseEntity.status(200).body(user);
        }catch (Exception ex){
            return ResponseEntity.internalServerError().body("Some error occurred");
        }
    }

    @DeleteMapping("/remove/{id}")
    public ResponseEntity<?> removeUser(@PathVariable String id){
        System.out.println(id);
        return ResponseEntity.status(200).body(userService.deleteUser(id));
    }
}
