package com.example.controller;
import com.example.model.Doctor;
import com.example.payload.request.DoctorPayload;
import com.example.payload.response.GenericResponse;
import com.example.services.DoctorService;
import com.example.exception.ResourceNotFoundException;
import jakarta.validation.Valid;
import org.slf4j.Logger;
import org.slf4j.LoggerFactory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import java.util.List;
import java.util.UUID;

@RestController
@RequestMapping("/doctor")
public class DoctorController {

    @Autowired
    DoctorService doctorService;

    public static final Logger logger = LoggerFactory.getLogger(DoctorController.class);

    @GetMapping("/test")
    public String test() {
        return "This is the doctor test route";
    }


    @GetMapping("/{id}")
    public ResponseEntity<?> getDoctorById(@PathVariable String id) throws ResourceNotFoundException {
        try {
            System.out.println(id);
            Doctor doctor = doctorService.getDoctorById(id);
            return ResponseEntity.status(200).body(new GenericResponse<>("Doctor fetched successfully", doctor));
        } catch (Exception ex) {
            logger.error("Some error occurred in get doctor by id {}", ex.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }


    @GetMapping("/email/{email}")
    public ResponseEntity<?> getDoctorByEmail(@PathVariable String email) throws ResourceNotFoundException {
        try {
            Doctor doctor = doctorService.getDoctorByEmail(email);
            return ResponseEntity.status(200).body(new GenericResponse<>("Doctor fetched successfully", doctor));
        } catch (Exception exception) {
            logger.error("Some error occured{}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllDoctors() throws Exception {
        try {
            List<Doctor> doctors = doctorService.getAllDoctors();
            return ResponseEntity.status(200).body(new GenericResponse<>("Doctors {}", doctors));
        } catch (Exception exception) {
            logger.error("Some error occured {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @PostMapping
    public ResponseEntity<?> saveDoctor(@Valid @RequestBody DoctorPayload doctorPayload) throws  Exception{
        try{
            Doctor doctor1 = doctorService.addDoctor(doctorPayload);
            return ResponseEntity.status(200).body(new GenericResponse<>("Doctor created", doctor1));
        }catch (Exception ex){
            logger.error("Some error occured : {}", ex.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @PutMapping("/id/{id}")
    public ResponseEntity<?> updateDoctor(@RequestBody DoctorPayload doctorPayload, String email){
        try{
            Doctor updatedDoc = doctorService.updateDoctor(email, doctorPayload);
            return ResponseEntity.status(200).body(new GenericResponse<>("Doctor updated: {}", updatedDoc));
        }catch (Exception exception){
            logger.error("Some error occurred {}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }

    @DeleteMapping("/id/{id}")
    public ResponseEntity<?> deleteDoctor(String id){
        try{
            doctorService.deleteDoctor(id);
            return  ResponseEntity.status(500).body("Doctor deleted successfully");
        }catch (Exception exception){
            logger.error("Some error occurred:{}", exception.getMessage());
            return ResponseEntity.status(500).body(new GenericResponse<>("Some error occurred"));
        }
    }
}

