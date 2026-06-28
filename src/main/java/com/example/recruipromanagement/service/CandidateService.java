package com.example.recruipromanagement.service;

import com.example.recruipromanagement.model.dto.request.CandidateCreateRequest;
import com.example.recruipromanagement.model.dto.request.CandidateUpdateRequest;
import com.example.recruipromanagement.model.dto.response.CandidateResponse;
import jakarta.validation.Valid;
import org.springframework.data.jpa.repository.Query;

import java.util.List;

public interface CandidateService {
    List<CandidateResponse> findAllCandidates();

    CandidateResponse createCandidate(@Valid CandidateCreateRequest request);

    CandidateResponse updateCandidateAddressAndBio(Long id, @Valid CandidateUpdateRequest request);
}
