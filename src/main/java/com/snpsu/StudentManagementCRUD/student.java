package com.snpsu.StudentManagementCRUD;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity // use for generating the table
public class student {
    @Id // primary key identification
    @GeneratedValue(strategy = GenerationType.IDENTITY) // used for autoincrement
    private Long id;
    private String name;
    private String course;

    // Getters and Setters
    // select the variables -> code -> select getters and setters -> select all -> click ok
    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getName() {
        return name;
    }

    public void setName(String name) {
        this.name = name;
    }

    public String getCourse() {
        return course;
    }

    public void setCourse(String course) {
        this.course = course;
    }
}
