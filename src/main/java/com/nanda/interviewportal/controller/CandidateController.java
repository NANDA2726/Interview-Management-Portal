package com.nanda.interviewportal.controller;

import com.nanda.interviewportal.dto.CandidateRequest;
import com.nanda.interviewportal.entity.Candidate;
import com.nanda.interviewportal.service.CandidateService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/candidates")
@CrossOrigin(origins = "http://localhost:5173")
public class CandidateController {

    private final CandidateService candidateService;

    public CandidateController(CandidateService candidateService) {
        this.candidateService = candidateService;
    }

    @PostMapping
    public ResponseEntity<Candidate> createCandidate(
            @RequestBody CandidateRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(candidateService.createCandidate(request));
    }

    @GetMapping
    public List<Candidate> getAllCandidates() {
        return candidateService.getAllCandidates();
    }

    @GetMapping("/{id}")
    public Candidate getCandidate(@PathVariable Long id) {
        return candidateService.getCandidateById(id);
    }

    @PutMapping("/{id}")
    public Candidate updateCandidate(
            @PathVariable Long id,
            @RequestBody CandidateRequest request) {

        return candidateService.updateCandidate(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteCandidate(@PathVariable Long id) {

        candidateService.deleteCandidate(id);
        return ResponseEntity.noContent().build();
    }
}