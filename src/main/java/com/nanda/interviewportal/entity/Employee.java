package com.nanda.interviewportal.entity;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;

@Entity
public abstract class Employee extends User {

    @Column(nullable = false, unique = true)
    private String employeeId;

    @Column(nullable = false)
    private String department;

    @Column(nullable = false)
    private Double salary;

    public Employee() {
    }

    public Employee(
            String name,
            String email,
            String employeeId,
            String department,
            Double salary
    ) {
        super(name, email);
        this.employeeId = employeeId;
        this.department = department;
        this.salary = salary;
    }

    public String getEmployeeId() {
        return employeeId;
    }

    public void setEmployeeId(String employeeId) {
        this.employeeId = employeeId;
    }

    public String getDepartment() {
        return department;
    }

    public void setDepartment(String department) {
        this.department = department;
    }

    public Double getSalary() {
        return salary;
    }

    public void setSalary(Double salary) {
        this.salary = salary;
    }
}