package com.nanda.interviewportal.service;

import com.nanda.interviewportal.entity.Interviewer;

import java.time.LocalDate;
import java.time.LocalTime;

public interface InterviewAssignmentService {

    Interviewer assignInterviewer(
            String requiredSkill,
            LocalDate interviewDate,
            LocalTime startTime,
            LocalTime endTime
    );
}