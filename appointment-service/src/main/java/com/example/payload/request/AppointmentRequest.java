package com.example.payload.request;


import com.example.models.AppointmentStatus;
import com.example.utils.ValidEnum;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Data
public class AppointmentRequest{

    private String id;

    @NotNull(message = "Doctor ID must not be null")
    private String doctorId;

    @NotNull(message = "Patient ID must not be null")
    private String patientId;

    @NotNull(message = "Appointment time must not be null")
    private LocalDateTime appointmentTime;

    @NotNull(message = "Status must be provided")
    @ValidEnum(message = "Status must be valid", enumClass = AppointmentStatus.class)
    private String status;

    private String doctorComments;
    private String notes;
}
