package com.nanda.interviewportal.service;

import com.nanda.interviewportal.dto.CandidateRequest;
import com.nanda.interviewportal.entity.Candidate;
import com.nanda.interviewportal.repository.CandidateRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class CandidateService {

    private final CandidateRepository candidateRepository;

    public CandidateService(CandidateRepository candidateRepository) {
        this.candidateRepository = candidateRepository;
    }

    public Candidate createCandidate(CandidateRequest request) {

        Candidate candidate = new Candidate(
                request.getName(),
                request.getEmail(),
                request.getPhone(),
                request.getExperience(),
                request.getPrimarySkill(),
                request.getStatus()
        );

        return candidateRepository.save(candidate);
    }

    public List<Candidate> getAllCandidates() {
        return candidateRepository.findAll();
    }

    public Candidate getCandidateById(Long id) {
        return candidateRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found with id: " + id));
    }

    public Candidate updateCandidate(Long id, CandidateRequest request) {

        Candidate candidate = getCandidateById(id);

        candidate.setName(request.getName());
        candidate.setEmail(request.getEmail());
        candidate.setPhone(request.getPhone());
        candidate.setExperience(request.getExperience());
        candidate.setPrimarySkill(request.getPrimarySkill());
        candidate.setStatus(request.getStatus());

        return candidateRepository.save(candidate);
    }

    public void deleteCandidate(Long id) {

        Candidate candidate = getCandidateById(id);
        candidateRepository.delete(candidate);
    }
}