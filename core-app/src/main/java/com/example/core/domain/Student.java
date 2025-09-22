package com.example.core.domain;

import javax.persistence.*;

@Entity
@Table(name = "students")
public class Student {
    @Id 
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String email;

    @Column(nullable = false)
    private Integer year;

    // Default constructor
    public Student() {}

    // Constructor with all fields
    public Student(String name, String email, Integer year) {
        this.name = name;
        this.email = email;
        this.year = year;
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