package com.example.recruipromanagement.model.dto.response;


import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateResponse {
    private Long id;
    private String fullName;
    private String email;
    private Integer age;
    private Integer yearsOfExperience;
    private String address;
    private String bio;
    private String phoneNumber;
}
