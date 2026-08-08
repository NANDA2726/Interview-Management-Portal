package com.nanda.interviewportal.controller;

import com.nanda.interviewportal.dto.ScheduleInterviewRequest;
import com.nanda.interviewportal.dto.ScheduleInterviewResponse;
import com.nanda.interviewportal.entity.Interview;
import com.nanda.interviewportal.service.InterviewService;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/interviews")
@CrossOrigin(origins = "http://localhost:5173")
public class InterviewController {

    private final InterviewService interviewService;

    public InterviewController(InterviewService interviewService) {
        this.interviewService = interviewService;
    }

    @PostMapping
    public ResponseEntity<ScheduleInterviewResponse> scheduleInterview(
            @RequestBody ScheduleInterviewRequest request) {

        return ResponseEntity
                .status(HttpStatus.CREATED)
                .body(interviewService.scheduleInterview(request));
    }

    @GetMapping
    public List<Interview> getAllInterviews() {
        return interviewService.getAllInterviews();
    }

    @GetMapping("/{id}")
    public Interview getInterview(@PathVariable Long id) {
        return interviewService.getInterviewById(id);
    }
}