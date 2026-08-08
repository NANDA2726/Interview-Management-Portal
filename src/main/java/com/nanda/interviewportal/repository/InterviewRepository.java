package com.nanda.interviewportal.repository;

import com.nanda.interviewportal.entity.Interview;
import org.springframework.data.jpa.repository.JpaRepository;

import java.time.LocalDate;
import java.time.LocalTime;

public interface InterviewRepository extends JpaRepository<Interview, Long> {

    boolean existsByInterviewerUserIdAndInterviewDateAndStartTimeLessThanAndEndTimeGreaterThan(
            Long interviewerId,
            LocalDate interviewDate,
            LocalTime endTime,
            LocalTime startTime
    );
}