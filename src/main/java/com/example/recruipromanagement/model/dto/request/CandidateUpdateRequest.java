package com.example.recruipromanagement.model.dto.request;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
public class CandidateUpdateRequest {
    @NotBlank(message = "Address not blank")
    private String address;

    @Size(min = 10, max = 200, message = "Bio must be between 10 and 200 characters")
    private String bio;
}
