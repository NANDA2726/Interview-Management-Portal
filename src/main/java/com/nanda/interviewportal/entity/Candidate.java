package com.nanda.interviewportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Candidate extends User {

    @Column(nullable = false)
    private String phone;

    @Column(nullable = false)
    private Integer experience;

    @Column(nullable = false)
    private String primarySkill;

    @Column(nullable = false)
    private String status;

    public Candidate() {
    }

    public Candidate(String name, String email,
                     String phone,
                     Integer experience,
                     String primarySkill,
                     String status) {

        super(name, email);
        this.phone = phone;
        this.experience = experience;
        this.primarySkill = primarySkill;
        this.status = status;
    }

    public String getPhone() {
        return phone;
    }

    public void setPhone(String phone) {
        this.phone = phone;
    }

    public Integer getExperience() {
        return experience;
    }

    public void setExperience(Integer experience) {
        this.experience = experience;
    }

    public String getPrimarySkill() {
        return primarySkill;
    }

    public void setPrimarySkill(String primarySkill) {
        this.primarySkill = primarySkill;
    }

    public String getStatus() {
        return status;
    }

    public void setStatus(String status) {
        this.status = status;
    }
}