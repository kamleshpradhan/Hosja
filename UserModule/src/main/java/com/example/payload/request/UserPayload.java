package com.example.payload.request;
import com.example.Enums.Gender;
import jakarta.validation.constraints.NotNull;
import lombok.*;

import java.io.Serializable;
import java.util.UUID;

@AllArgsConstructor
@NoArgsConstructor
@Getter
@Setter
@Data
public class UserPayload implements Serializable {
    @NotNull
    private String name;
    @NotNull
    private String email;
    @NotNull
    private String phoneNo;
    @NotNull
    private Integer age;
    @NotNull
    private Gender gender;
    private UUID id;
}
