package com.nanda.interviewportal.service;

import com.nanda.interviewportal.dto.ScheduleInterviewRequest;
import com.nanda.interviewportal.dto.ScheduleInterviewResponse;
import com.nanda.interviewportal.entity.Candidate;
import com.nanda.interviewportal.entity.Interview;
import com.nanda.interviewportal.entity.Interviewer;
import com.nanda.interviewportal.repository.CandidateRepository;
import com.nanda.interviewportal.repository.InterviewRepository;
import com.nanda.interviewportal.repository.InterviewerRepository;
import jakarta.transaction.Transactional;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;

@Service
public class InterviewService {

    private final CandidateRepository candidateRepository;
    private final InterviewRepository interviewRepository;
    private final InterviewerRepository interviewerRepository;
    private final InterviewAssignmentService interviewAssignmentService;

    public InterviewService(
            CandidateRepository candidateRepository,
            InterviewRepository interviewRepository,
            InterviewerRepository interviewerRepository,
            InterviewAssignmentService interviewAssignmentService
    ) {
        this.candidateRepository = candidateRepository;
        this.interviewRepository = interviewRepository;
        this.interviewerRepository = interviewerRepository;
        this.interviewAssignmentService = interviewAssignmentService;
    }

    @Transactional
    public ScheduleInterviewResponse scheduleInterview(
            ScheduleInterviewRequest request
    ) {

        if (!request.getEndTime().isAfter(request.getStartTime())) {
            throw new IllegalArgumentException(
                    "End time must be after start time"
            );
        }

        Candidate candidate = candidateRepository
                .findById(request.getCandidateId())
                .orElseThrow(() ->
                        new RuntimeException("Candidate not found"));

        Interviewer interviewer =
                interviewAssignmentService.assignInterviewer(
                        request.getRequiredSkill(),
                        request.getInterviewDate(),
                        request.getStartTime(),
                        request.getEndTime()
                );

        if (interviewer == null) {
            throw new RuntimeException(
                    "No eligible interviewer available for this time slot"
            );
        }

        int previousLoad = interviewer.getInterviewLoad();

        Interview interview = new Interview(
                candidate,
                interviewer,
                request.getInterviewDate(),
                request.getStartTime(),
                request.getEndTime(),
                request.getInterviewRound(),
                request.getRequiredSkill()
        );

        Interview savedInterview =
                interviewRepository.save(interview);

        interviewer.setInterviewLoad(previousLoad + 1);

        interviewer.setLastAssignmentTime(
                LocalDateTime.of(
                        request.getInterviewDate(),
                        request.getStartTime()
                )
        );

        interviewerRepository.save(interviewer);

        candidate.setStatus("SCHEDULED");
        candidateRepository.save(candidate);

        return new ScheduleInterviewResponse(
                savedInterview.getInterviewId(),
                candidate.getName(),
                request.getRequiredSkill(),
                interviewer.getName(),
                interviewer.getEmployeeId(),
                previousLoad,
                interviewer.getInterviewLoad(),
                "Selected as the least-loaded eligible interviewer "
                        + "with the required skill and no scheduling conflict."
        );
    }

    public List<Interview> getAllInterviews() {
        return interviewRepository.findAll();
    }

    public Interview getInterviewById(Long id) {

        return interviewRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException(
                                "Interview not found with id: " + id
                        ));
    }
}