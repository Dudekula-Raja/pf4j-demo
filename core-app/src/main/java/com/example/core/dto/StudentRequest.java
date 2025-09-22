package com.example.core.dto;

import javax.validation.constraints.*;

public class StudentRequest {
    @NotBlank(message = "Name is required")
    private String name;

    @Email(message = "Email should be valid")
    @NotBlank(message = "Email is required")
    private String email;

    @Min(value = 1, message = "Year should be at least 1")
    @Max(value = 8, message = "Year should be at most 8")
    @NotNull(message = "Year is required")
    private Integer year;

    // Default constructor
    public StudentRequest() {}

    // Constructor with all fields
    public StudentRequest(String name, String email, Integer year) {
        this.name = name;
        this.email = email;
        this.year = year;
    }

    // Getters and setters
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public Integer getYear() { return year; }
    public void setYear(Integer year) { this.year = year; }
}