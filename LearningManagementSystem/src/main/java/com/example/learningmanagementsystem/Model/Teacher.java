package com.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class Teacher {

  @NotEmpty(message = "ID must not be empty")
  @Size(min = 5, max = 5, message = "ID must be exactly 5 characters")
  private String id;

  @NotEmpty(message = "Name must not be empty")
  @Size(min=2,max=10,message = "Name must be between 2 to 10")
  private String name;

  @Email
  private String email;

  @NotEmpty(message = "Course IDs must not be empty")
  private List<String> courseIds;

  @NotNull(message = "Must not be empty")
  @Positive(message = "Salary must be positive")
  private double salary;

  @NotEmpty(message = "Student IDs must not be empty")
  private List<String> studentIds;

  @AssertFalse
  private boolean takeBreak;

}
