package com.example.recruipromanagement.model.dto.request;


import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class JobCreateDTO {

    @NotBlank(message = "Title Not Blank")
    private String title;

    @Valid
    @NotNull(message = "Must have Company")
    private CompanyDTO company;

}
