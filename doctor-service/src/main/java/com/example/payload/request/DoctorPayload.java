package com.example.payload.request;
import com.example.model.DoctorStatus;
import com.example.utils.ValidEnum;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class DoctorPayload {
    @NotBlank
    @Size(max = 15, message = "must be 15 characters or less")
    private String firstName;

    @NotBlank
    @Size(max = 15, message = "must be 15 characters or less")
    private String lastName;

    @NotBlank
    @Email
    private String email;

    @NotBlank
    private String phone;

    @NotBlank
    @Size(max = 200, message = "must be 500 chars or less")
    private String speciality;

    @NotNull(message = "must be provided")
    @Min(value = 0L, message = "must be positive")
    private Integer Experience;

    @NotNull(message = "must be provided")
    @ValidEnum(message = "must be valid", enumClass = DoctorStatus.class)
    private String status;
}
