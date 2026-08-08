package com.nanda.interviewportal.repository;

import com.nanda.interviewportal.entity.Interviewer;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.List;

public interface InterviewerRepository extends JpaRepository<Interviewer, Long> {

    List<Interviewer> findByPrimarySkillIgnoreCaseAndAvailableTrue(
            String primarySkill
    );
}