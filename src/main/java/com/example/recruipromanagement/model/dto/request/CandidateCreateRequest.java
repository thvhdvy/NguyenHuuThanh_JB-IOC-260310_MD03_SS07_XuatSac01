package com.example.recruipromanagement.model.dto.request;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

import java.util.Map;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateCreateRequest {
    @NotBlank(message = "Full Name Not Blank")
    @Size(max = 50, message = "Full Name length <= 50")
    private String fullName;

    @NotBlank(message = "Email Not Blank")
    @Email(message = "Email not valid")
    private String email;

    @NotNull(message = "age must have value")
    @Min(value = 18, message = "Min age = 18")
    @Max(value = 99, message = "Max age = 99")
    private Integer age;

    @NotNull(message = "years of Exp must have value")
    @PositiveOrZero(message = "YoE >= 0")
    private Integer yearsOfExperience;

    @Pattern(regexp = "^(03|05|07|08|09)\\d{8}$", message = "Invalid phone number")
    private String phoneNumber;
}
