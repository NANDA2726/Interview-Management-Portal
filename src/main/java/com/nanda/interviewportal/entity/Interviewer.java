package com.nanda.interviewportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

import java.time.LocalDateTime;

@Entity
public class Interviewer extends Employee {

    @Column(nullable = false)
    private String primarySkill;

    @Column(nullable = false)
    private Integer interviewLoad;

    @Column(nullable = false)
    private Integer maxLoad;

    @Column(nullable = false)
    private Boolean available;

    private LocalDateTime lastAssignmentTime;

    public Interviewer() {
    }

    public Interviewer(String name,
                       String email,
                       String employeeId,
                       String department,
                       Double salary,
                       String primarySkill) {

        super(name, email, employeeId, department, salary);

        this.primarySkill = primarySkill;
        this.interviewLoad = 0;
        this.maxLoad = 5;
        this.available = true;
        this.lastAssignmentTime = null;
    }

    public String getPrimarySkill() {
        return primarySkill;
    }

    public void setPrimarySkill(String primarySkill) {
        this.primarySkill = primarySkill;
    }

    public Integer getInterviewLoad() {
        return interviewLoad;
    }

    public void setInterviewLoad(Integer interviewLoad) {
        this.interviewLoad = interviewLoad;
    }

    public Integer getMaxLoad() {
        return maxLoad;
    }

    public void setMaxLoad(Integer maxLoad) {
        this.maxLoad = maxLoad;
    }

    public Boolean getAvailable() {
        return available;
    }

    public void setAvailable(Boolean available) {
        this.available = available;
    }

    public LocalDateTime getLastAssignmentTime() {
        return lastAssignmentTime;
    }

    public void setLastAssignmentTime(LocalDateTime lastAssignmentTime) {
        this.lastAssignmentTime = lastAssignmentTime;
    }
}