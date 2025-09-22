package com.example.core.dto;

import com.example.core.domain.Student;

public class StudentResponse {
    private Long id;
    private String name;
    private String email;
    private Integer year;

    // Default constructor
    public StudentResponse() {}

    // Constructor with all fields
    public StudentResponse(Long id, String name, String email, Integer year) {
        this.id = id;
        this.name = name;
        this.email = email;
        this.year = year;
    }

    public static StudentResponse from(Student student) {
        StudentResponse response = new StudentResponse();
        response.id = student.getId();
        response.name = student.getName();
        response.email = student.getEmail();
        response.year = student.getYear();
        return response;
    }

    // Getters and setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}