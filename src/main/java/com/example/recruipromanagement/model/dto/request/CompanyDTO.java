package com.example.recruipromanagement.model.dto.request;

import jakarta.validation.Valid;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@Builder
@AllArgsConstructor
@NoArgsConstructor
public class CompanyDTO {
    @Valid
    @NotBlank(message = "Company Name Must Not Be Blank")
    private String name;

    @Size(min=10, max=13, message = "Tax Code must be betweenn 10 - 13")
    private String taxCode;
}
