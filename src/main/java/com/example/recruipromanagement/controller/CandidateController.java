package com.example.recruipromanagement.controller;

import com.example.recruipromanagement.model.dto.request.CandidateCreateRequest;
import com.example.recruipromanagement.model.dto.request.CandidateUpdateRequest;
import com.example.recruipromanagement.model.dto.response.ApiResponse;
import com.example.recruipromanagement.model.dto.response.CandidateResponse;
import com.example.recruipromanagement.service.CandidateService;
import jakarta.validation.Valid;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
public class CandidateController {
    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @GetMapping
    public ResponseEntity<ApiResponse<List<CandidateResponse>>> findAllCandidates() {
        return ResponseEntity.ok(new ApiResponse<>(true, "Candidates found", candidateService.findAllCandidates()));
    }

    @PostMapping
    public ResponseEntity<ApiResponse<CandidateResponse>> createCandidate(@Valid @RequestBody CandidateCreateRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(new ApiResponse<>(true, "Candidate created", candidateService.createCandidate(request)));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<CandidateResponse>> updateCandidate(@PathVariable Long id, @Valid @ModelAttribute CandidateUpdateRequest request) {
        return ResponseEntity.ok(new ApiResponse<>(true, "Address and Bio updated", candidateService.updateCandidateAddressAndBio(id, request)));
    }
}
