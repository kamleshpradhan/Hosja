package com.example.services;

import com.example.exception.InvalidDoctorStatusException;
import com.example.exception.ResourceNotFoundException;
import com.example.model.Doctor;
import com.example.model.DoctorStatus;
import com.example.payload.request.DoctorPayload;
import com.example.repository.DoctorRepository;
import org.slf4j.LoggerFactory;
import org.slf4j.Logger;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;
import java.util.UUID;


@Service
public class DoctorService {
    private static  final Logger logger = LoggerFactory.getLogger(DoctorService.class);
    @Autowired
    DoctorRepository doctorRepository;

    public List<Doctor> getAllDoctors(){
        List<Doctor> doctorList = doctorRepository.findAll();
        logger.debug("Number of doctors fetched: {}", doctorList.size());
        return new ArrayList<>(doctorList);
    }

    public Doctor addDoctor(DoctorPayload doctorPayload) throws Exception{
        System.out.println(doctorPayload.getEmail());
        Optional<Doctor> optionalDoctor = doctorRepository.findByEmail(doctorPayload.getEmail());
        if(optionalDoctor.isPresent()){
            logger.error("Failed to add doctor: A doctor is already present {}", doctorPayload.getEmail());
            throw new Exception("A doctor with email already exists");
        }
        Doctor doctor1 = new Doctor(
                doctorPayload.getFirstName(),
                doctorPayload.getLastName(),
                doctorPayload.getEmail(),
                doctorPayload.getPhone(),
                doctorPayload.getSpeciality(),
                doctorPayload.getExperience(),
                DoctorStatus.fromValue(doctorPayload.getStatus()));
        logger.debug("Saved doctor with email: {}",doctorPayload.getEmail());
        return doctorRepository.save(doctor1);
    }
    public Doctor getDoctorById(String id) throws ResourceNotFoundException {

            UUID uuid = UUID.fromString(id);
            Optional<Doctor> getDoctor = doctorRepository.findById(uuid);
            if (getDoctor.isEmpty()) {
                throw new ResourceNotFoundException("Doctor with id not found: {}" + id);
            }
            return getDoctor.get();
    }
    public Doctor getDoctorByEmail(String email) throws ResourceNotFoundException{
        Optional<Doctor> doctor = doctorRepository.findByEmail(email);
        if(doctor.isEmpty()){
            throw new ResourceNotFoundException("Doctor not found");
        }
        return doctor.get();
    }
    public Doctor updateDoctor(String email, DoctorPayload doc) throws ResourceNotFoundException, InvalidDoctorStatusException {
        Optional<Doctor> doctor = doctorRepository.findByEmail(email);
        if(doctor.isEmpty()){
            throw new ResourceNotFoundException("Doctor not found");
        }

        Doctor doctorToUpdate = doctor.get();
        doctorToUpdate.setFirstName(doc.getFirstName());
        doctorToUpdate.setLastName(doc.getLastName());
        doctorToUpdate.setEmail(doc.getEmail());
        doctorToUpdate.setPhone(doc.getPhone());
        doctorToUpdate.setSpeciality(doc.getSpeciality());
        doctorToUpdate.setExperience(doc.getExperience());
        doctorToUpdate.setStatus(DoctorStatus.fromValue(doc.getStatus()));
        return doctorRepository.save(doctorToUpdate);
    }

    public void deleteDoctor(String id) throws ResourceNotFoundException, InvalidDoctorStatusException {
        UUID uuid = UUID.fromString(id);
        Optional<Doctor> optionalDoctor = doctorRepository.findById(uuid);
        if(optionalDoctor.isEmpty()){
            throw new ResourceNotFoundException("Doctor not found with id: " + id);
        }
        Doctor doctor = optionalDoctor.get();
        doctor.setStatus(DoctorStatus.fromValue("DISABLED"));
        doctorRepository.save(doctor);
    }
}
