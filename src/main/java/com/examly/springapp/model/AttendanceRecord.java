package com.examly.springapp.model;
import jakarta.persistence.*;

@Entity
public class AttendanceRecord {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String employeeCode;

    public AttendanceRecord() {}

    public Long getId() { 
        return id; 
    }
    public String getEmployeeCode() { 
        return employeeCode; 
    }
    public void setEmployeeCode(String employeeCode) { 
        this.employeeCode = employeeCode;
     }
}

