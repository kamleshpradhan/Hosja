package com.example.repository;
import com.example.models.Appointment;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.UUID;

@Repository
public interface AppointmentRepository extends JpaRepository<Appointment, UUID>{
    @Query(value = "Select * from appointment where doctor_id = :doctor_Id", nativeQuery = true)
    List<Appointment> findByDoctor_Id(String doctor_Id, Sort sort);
    @Query(value = "Select * from appointment where patient_id = :patient_Id", nativeQuery = true)
    List<Appointment> findByPatient_Id(String patient_Id, Sort sort);
    List<Appointment> findAllByOrderByAppointmentTimeAsc();
}
