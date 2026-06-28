package com.example.recruipromanagement.service.impl;

import com.example.recruipromanagement.exception.DuplicateResourceException;
import com.example.recruipromanagement.exception.ResourceNotFoundException;
import com.example.recruipromanagement.model.dto.request.CandidateCreateRequest;
import com.example.recruipromanagement.model.dto.request.CandidateUpdateRequest;
import com.example.recruipromanagement.model.dto.response.CandidateResponse;
import com.example.recruipromanagement.model.entity.Candidate;
import com.example.recruipromanagement.repository.CandidateRepository;
import com.example.recruipromanagement.service.CandidateService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateServiceImpl implements CandidateService {

    @Autowired
    private CandidateRepository candidateRepository;

    @Override
    public List<CandidateResponse> findAllCandidates() {
        return candidateRepository.findAllCandidates();
    }

    @Override
    public CandidateResponse createCandidate(CandidateCreateRequest request) {
        if (candidateRepository.existsByEmail(request.getEmail())) {
            throw new DuplicateResourceException("Email already exists");
        }
        if (request.getYearsOfExperience() > request.getAge() - 18) {
            throw new IllegalArgumentException(
                    "Years of experience is invalid");
        }
        Candidate candidate = new Candidate();
        candidate.setFullName(request.getFullName());
        candidate.setEmail(request.getEmail());
        candidate.setAge(request.getAge());
        candidate.setYearsOfExperience(request.getYearsOfExperience());
        candidate.setPhoneNumber(request.getPhoneNumber());
        Candidate savedCandidate = candidateRepository.save(candidate);
        return new CandidateResponse(savedCandidate.getId(), savedCandidate.getFullName(), savedCandidate.getEmail(), savedCandidate.getAge(), savedCandidate.getYearsOfExperience(), savedCandidate.getAddress(), savedCandidate.getBio(), savedCandidate.getPhoneNumber());
    }

    @Override
    public CandidateResponse updateCandidateAddressAndBio(Long id, CandidateUpdateRequest request) {
        Candidate candidate = candidateRepository.findById(id).orElseThrow(() -> new ResourceNotFoundException("Candidate not found"));
        candidate.setAddress(request.getAddress());
        candidate.setBio(request.getBio());
        Candidate updated = candidateRepository.save(candidate);
        return new CandidateResponse(updated.getId(), updated.getFullName(), updated.getEmail(), updated.getAge(), updated.getYearsOfExperience(), updated.getAddress(), updated.getBio(), updated.getPhoneNumber());
    }
}
