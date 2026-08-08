package com.nanda.interviewportal.service;

import com.nanda.interviewportal.dto.InterviewerRequest;
import com.nanda.interviewportal.entity.Interviewer;
import com.nanda.interviewportal.repository.InterviewerRepository;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class InterviewerService {

    private final InterviewerRepository interviewerRepository;

    public InterviewerService(InterviewerRepository interviewerRepository) {
        this.interviewerRepository = interviewerRepository;
    }

    public Interviewer createInterviewer(InterviewerRequest request) {

        Interviewer interviewer = new Interviewer(
                request.getName(),
                request.getEmail(),
                request.getEmployeeId(),
                request.getDepartment(),
                request.getSalary(),
                request.getPrimarySkill()
        );

        if (request.getMaxLoad() != null) {
            interviewer.setMaxLoad(request.getMaxLoad());
        }

        return interviewerRepository.save(interviewer);
    }

    public List<Interviewer> getAllInterviewers() {
        return interviewerRepository.findAll();
    }

    public Interviewer getInterviewerById(Long id) {
        return interviewerRepository.findById(id)
                .orElseThrow(() ->
                        new RuntimeException("Interviewer not found with id: " + id));
    }

    public Interviewer updateInterviewer(Long id, InterviewerRequest request) {

        Interviewer interviewer = getInterviewerById(id);

        interviewer.setName(request.getName());
        interviewer.setEmail(request.getEmail());
        interviewer.setEmployeeId(request.getEmployeeId());
        interviewer.setDepartment(request.getDepartment());
        interviewer.setSalary(request.getSalary());
        interviewer.setPrimarySkill(request.getPrimarySkill());

        if (request.getMaxLoad() != null) {
            interviewer.setMaxLoad(request.getMaxLoad());
        }

        return interviewerRepository.save(interviewer);
    }

    public void deleteInterviewer(Long id) {

        Interviewer interviewer = getInterviewerById(id);
        interviewerRepository.delete(interviewer);
    }
}