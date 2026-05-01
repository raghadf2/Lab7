package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Enrollment {

    @NotEmpty(message = "Enrollment ID must not be empty")
    @Size(min = 5, max = 5, message = "Enrollment ID must be 5 characters")
    private String enrollmentId;

    @NotEmpty(message = "Student ID must not be empty")
    @Size(min = 5, max = 5, message = "Student ID must be 5 characters")
    private String studentId;

    @NotEmpty(message = "Course ID must not be empty")
    @Size(min = 5, max = 5, message = "Course ID must be 5 characters")
    private String courseId;

    @NotEmpty(message = "Status must not be empty")
    @Pattern(regexp = "(?i)pending|approved|rejected", message = "Status must be pending, approved, or rejected")
    private String status;

    @NotEmpty(message = "Enroll date must not be empty")
    private String enrollDate;
}
