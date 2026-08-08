package com.nanda.interviewportal.controller;

import com.nanda.interviewportal.dto.InterviewerRequest;
import com.nanda.interviewportal.entity.Interviewer;
import com.nanda.interviewportal.service.InterviewerService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviewers")
@CrossOrigin(origins = "http://localhost:5173")
public class InterviewerController {

    private final InterviewerService interviewerService;

    public InterviewerController(InterviewerService interviewerService) {
        this.interviewerService = interviewerService;
    }

    @PostMapping
    public ResponseEntity<Interviewer> createInterviewer(
            @RequestBody InterviewerRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(interviewerService.createInterviewer(request));
    }

    @GetMapping
    public List<Interviewer> getAllInterviewers() {
        return interviewerService.getAllInterviewers();
    }

    @GetMapping("/{id}")
    public Interviewer getInterviewer(@PathVariable Long id) {
        return interviewerService.getInterviewerById(id);
    }

    @PutMapping("/{id}")
    public Interviewer updateInterviewer(
            @PathVariable Long id,
            @RequestBody InterviewerRequest request) {

        return interviewerService.updateInterviewer(id, request);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteInterviewer(@PathVariable Long id) {

        interviewerService.deleteInterviewer(id);
        return ResponseEntity.noContent().build();
    }
}