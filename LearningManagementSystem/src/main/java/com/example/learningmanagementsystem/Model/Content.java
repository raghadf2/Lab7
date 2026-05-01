package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.NotEmpty;
import jakarta.validation.constraints.Pattern;
import jakarta.validation.constraints.Size;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class Content {

    @NotEmpty(message = "Content ID must not be empty")
    @Size(min=5,max=5,message = "Content ID must be 5 characters")
    private String contentId;

    @NotEmpty(message = "Title must not be empty")
    @Size(min=5,max=15,message = "Title must be between 5 to 15 characters")
    private String title;

    @NotEmpty(message = "Description must not be empty")
    @Size(min=20,message = "Description must be at least 20 characters")
    private String description;

    @NotEmpty(message = "Course ID must not be empty")
    @Size(min=5,max=5,message = "Course ID must be 5 characters")
    private String courseId;

    @NotEmpty(message = "Type must not be empty")
    @Pattern(regexp = "(?i)video|pdf|text", message = "Type must be video, pdf, or text")
    private String type;
}
