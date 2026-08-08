package com.nanda.interviewportal.service.impl;

import com.nanda.interviewportal.entity.Interviewer;
import com.nanda.interviewportal.repository.InterviewRepository;
import com.nanda.interviewportal.repository.InterviewerRepository;
import com.nanda.interviewportal.service.InterviewAssignmentService;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.time.LocalTime;
import java.util.Comparator;
import java.util.List;

@Service
public class InterviewAssignmentServiceImpl
        implements InterviewAssignmentService {

    private final InterviewerRepository interviewerRepository;
    private final InterviewRepository interviewRepository;

    public InterviewAssignmentServiceImpl(
            InterviewerRepository interviewerRepository,
            InterviewRepository interviewRepository
    ) {
        this.interviewerRepository = interviewerRepository;
        this.interviewRepository = interviewRepository;
    }

    @Override
    public Interviewer assignInterviewer(
            String requiredSkill,
            LocalDate interviewDate,
            LocalTime startTime,
            LocalTime endTime
    ) {

        List<Interviewer> eligibleInterviewers =
                interviewerRepository
                        .findByPrimarySkillIgnoreCaseAndAvailableTrue(requiredSkill);

        return eligibleInterviewers.stream()
                .filter(interviewer ->
                        interviewer.getInterviewLoad() < interviewer.getMaxLoad()
                )
                .filter(interviewer ->
                        !interviewRepository
                                .existsByInterviewerUserIdAndInterviewDateAndStartTimeLessThanAndEndTimeGreaterThan(
                                        interviewer.getUserId(),
                                        interviewDate,
                                        endTime,
                                        startTime
                                )
                )
                .min(
                        Comparator
                                .comparing(Interviewer::getInterviewLoad)
                                .thenComparing(
                                        Interviewer::getLastAssignmentTime,
                                        Comparator.nullsFirst(
                                                Comparator.naturalOrder()
                                        )
                                )
                                .thenComparing(Interviewer::getEmployeeId)
                )
                .orElse(null);
    }
}