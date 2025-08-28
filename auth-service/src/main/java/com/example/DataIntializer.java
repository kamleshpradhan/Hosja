package com.example;

import com.example.models.Role;
import com.example.models.UserRole;
import com.example.payload.request.SignupRequest;
import com.example.repository.RoleRepository;
import com.example.services.AuthService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.data.mongodb.core.MongoTemplate;
import org.springframework.stereotype.Component;
import org.bson.Document;
import java.util.HashSet;
import java.util.List;
import java.util.UUID;

@Component
public class DataIntializer {

    @Autowired
    private AuthService authService;

    @Bean
    public CommandLineRunner intializeData(RoleRepository roleRepository,
                                           MongoTemplate mongoTemplate){

        return  args -> {
            if(!mongoTemplate.collectionExists("roles") || mongoTemplate.findAll(Role.class,"roles").isEmpty()){
                Role adminRole = new Role(UserRole.ROLE_ADMIN);
                roleRepository.save(adminRole);
                System.out.println("Created Admin Role");

                Role doctorRole = new Role(UserRole.ROLE_DOCTOR);
                roleRepository.save(doctorRole);
                System.out.println("Created Doctor Role");

                Role patientRole = new Role(UserRole.ROLE_PATIENT);
                roleRepository.save(patientRole);
                System.out.println("Created Patient Role");
            }else{
                System.out.println("Roles already exist. Skipping role creation");
            }

            if(!mongoTemplate.collectionExists("users")){
                SignupRequest adminUser = new SignupRequest(
                        "admin",
                        "admin@gmail.com",
                        new HashSet<>(List.of("admin")),
                        "admin123");
                SignupRequest doctorUser = new SignupRequest(
                        "doctor",
                        "doctor@gmail.com",
                        new HashSet<>(List.of("admin")),
                        "admin123");
                SignupRequest patientUser = new SignupRequest(
                        "patient",
                        "patient@gmail.com",
                        new HashSet<>(List.of("admin")),
                        "admin123");
                authService.registerUser(adminUser);
                authService.registerUser(doctorUser);
                authService.registerUser(patientUser);
            }else{
                System.out.println("Users already exist. Skipping user creation.");
            }
            if (!mongoTemplate.collectionExists("doctors")) {
                Document doctor = new Document()
                        .append("firstName", "Sample")
                        .append("lastName", "Doctor")
                        .append("email", "doctorhungrycoders@gmail.com")
                        .append("phone", "123456789")
                        .append("speciality", "Gynic, General Medicine")
                        .append("yearsOfExperience", 4)
                        .append("status", "AVAILABLE")
                        .append("_id", UUID.randomUUID().toString());
                mongoTemplate.insert(doctor, "doctors");
                System.out.println("Inserted sample doctor data.");
            } else {
                System.out.println("Doctors collection already exists. Skipping insertion.");
            }

            // Check and insert into Patients collection
            if (!mongoTemplate.collectionExists("patients")) {
                Document patient = new Document()
                        .append("firstName", "Sample")
                        .append("lastName", "Patient")
                        .append("email", "patienthungrycoders@gmail.com")
                        .append("phone", "123456789")
                        .append("age", 30)
                        .append("_id", UUID.randomUUID().toString());
                mongoTemplate.insert(patient, "patients");
                System.out.println("Inserted sample patient data.");
            } else {
                System.out.println("Patients collection already exists. Skipping insertion.");
            }
            System.out.println("Data initialization complete!");
        };
    }
}
