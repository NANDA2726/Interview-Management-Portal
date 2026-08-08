package com.nanda.interviewportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class HR extends Employee {

    @Column(nullable = false)
    private String designation;

    public HR() {
    }

    public HR(String name,
              String email,
              String employeeId,
              String department,
              Double salary,
              String designation) {

        super(name, email, employeeId, department, salary);
        this.designation = designation;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }
}