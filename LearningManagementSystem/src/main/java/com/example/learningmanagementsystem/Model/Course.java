package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.NotNull;
import jakarta.validation.constraints.Positive;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Course {

    @NotEmpty(message = "Course ID must not be empty")
    @Size(min=5,max=5,message = "Course ID must be 5 characters")
    private String Id;

    @NotEmpty(message = "Course Title must not be empty")
    @Size(min=5,max=15,message = "Course Title must be between 5 to 15 characters")
    private String Title;

    @NotEmpty(message = "Description must not be empty")
    @Size(min=20,message = "Description must be at least 20 characters")
    private String description;

    @NotEmpty(message = "Instructor ID must not be empty")
    @Size(min=5,max=5,message = "Instructor ID must be 5 characters")
    private String instructorId;

    @NotNull(message = "Duration course must not be empty")
    @Positive(message = "Duration course must be positive")
    private int durationInWeeks;
}
