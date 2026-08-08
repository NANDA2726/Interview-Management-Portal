package com.nanda.interviewportal.repository;

import com.nanda.interviewportal.entity.Candidate;
import org.springframework.data.jpa.repository.JpaRepository;

public interface CandidateRepository extends JpaRepository<Candidate, Long> {
}