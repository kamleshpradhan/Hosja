package com.example.controllers;
import com.example.models.Appointment;
import com.example.payload.request.AppointmentRequest;
import com.example.payload.response.GenericResponse;
import com.example.services.AppointmentService;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;

@RestController
@CrossOrigin(origins = "*", allowedHeaders = "*")
@RequestMapping("/appointment")
public class AppointmentController {

    @Autowired
    AppointmentService appointmentService;
    public static final Logger logger = LoggerFactory.getLogger(AppointmentController.class);

    @GetMapping("/test")
    public String test(){
        return "Test route in appointment";
    }

    @PostMapping("/create")
    public ResponseEntity<?> createAppointment(@RequestBody AppointmentRequest appointmentRequest){
        try{
            appointmentService.bookAppointment(appointmentRequest);
            return  ResponseEntity.status(200).body(new GenericResponse<>("Appointment created successfully"));
        }catch (Exception exception){
            logger.error("Some error occurred while creating appointment: {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @GetMapping("/doctor/{doctorId}")
    public ResponseEntity<?> getAppointmentsByDoctorId(@PathVariable String doctorId){
        try{
            List<Appointment> allAppointments = appointmentService.getByDoctorId(doctorId);
            return ResponseEntity.status(200).body(new GenericResponse<>("Appointments {}", allAppointments));
        }catch (Exception exception){
            logger.error("Some error occurred while fetching doctors appointments: {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @GetMapping("/patient/{patientId}")
    public ResponseEntity<?> getAppointmentByPatientId(@PathVariable String patientId){
        try{
            List<Appointment> allAppointments = appointmentService.getByPatientId(patientId);
            return ResponseEntity.status(200).body(new GenericResponse<>("Appointments {}", allAppointments));
        }catch (Exception exception){
            logger.error("Some error occurred while fetching patient appointments: {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllAppointments(){
        try{
            List<Appointment> allAppointments = appointmentService.getAllAppointments();
            return ResponseEntity.status(200).body(new GenericResponse<>("Appointments {}", allAppointments));
        }catch (Exception exception){
            logger.error("Some error occurred while fetching appointments: {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @PutMapping
    public ResponseEntity<?> updateAppointment(@Valid @RequestBody AppointmentRequest appointmentRequest){
        try{
            appointmentService.updateAppointment(appointmentRequest);
            return ResponseEntity.status(200).body("Appointment updated successfully");
        }catch (Exception exception){
            logger.error("Some error occurred while updating appointment: {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }
}
