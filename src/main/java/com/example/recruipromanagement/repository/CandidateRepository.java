package com.example.recruipromanagement.repository;

import com.example.recruipromanagement.model.dto.response.CandidateResponse;
import com.example.recruipromanagement.model.entity.Candidate;
import jakarta.validation.constraints.Email;
import jakarta.validation.constraints.NotBlank;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface CandidateRepository extends JpaRepository<Candidate, Long> {
    @Query("""
SELECT new com.example.recruipromanagement.model.dto.response.CandidateResponse(c.id, c.fullName, c.email,c.age, c.yearsOfExperience, c.address, c.bio, c.phoneNumber)
FROM Candidate c""")
    List<CandidateResponse> findAllCandidates();

    boolean existsByEmail(@NotBlank(message = "Email Not Blank") @Email(message = "Email not valid") String email);
}
