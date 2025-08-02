package com.example.models;
import jakarta.persistence.*;
import lombok.*;
import org.hibernate.annotations.JdbcTypeCode;
import org.hibernate.type.SqlTypes;

import javax.print.Doc;
import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Entity
public class Appointment {
    @JdbcTypeCode(SqlTypes.JSON)
    private Doctor doctor;
    @JdbcTypeCode(SqlTypes.JSON)
    private Patient patient;
    private LocalDateTime appointmentTime;
    private AppointmentStatus appointmentStatus;
    private String notes;
    private String doctorComments;
    @Id
    @GeneratedValue(strategy = GenerationType.UUID)
    private UUID id;
}
