package com.example.recruipromanagement.controller;

import com.example.recruipromanagement.model.dto.request.JobCreateDTO;
import com.example.recruipromanagement.model.dto.response.ApiResponse;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/jobs")
public class JobController {

    @PostMapping
    public ResponseEntity<ApiResponse<?>> createJob(@Valid @RequestBody JobCreateDTO request) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Job created", request));
    }
}
