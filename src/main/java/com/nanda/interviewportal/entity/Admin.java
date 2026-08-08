package com.nanda.interviewportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public class Admin extends Employee {

    @Column(nullable = false)
    private String accessLevel;

    public Admin() {
    }

    public Admin(String name,
                 String email,
                 String employeeId,
                 String department,
                 Double salary,
                 String accessLevel) {

        super(name, email, employeeId, department, salary);
        this.accessLevel = accessLevel;
    }

    public String getAccessLevel() {
        return accessLevel;
    }

    public void setAccessLevel(String accessLevel) {
        this.accessLevel = accessLevel;
    }
}