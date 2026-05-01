package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Student {

    @NotEmpty(message = "ID must not be empty")
    @Size(min = 5, max = 5, message = "ID must be exactly 5 characters")
    private String id;

    @NotEmpty(message = "Name must not be empty")
    @Size(min=2,max=10,message = "Name must be between 2 to 10")
    private String name;

    @NotNull(message = "Age must not be empty")
    @Positive(message = "Age must be positive")
    private int age;

    @NotEmpty(message = "Courses IDs must not be empty")
    private List<String> courses;

    @NotEmpty(message = "Degrees IDs must not be empty")
    private List<String> degrees;

    @NotNull(message = "Age must not be empty")
    @Positive(message = "GPA must be positive")
    private double gpa;

    @AssertFalse
    private boolean bonus;

}
