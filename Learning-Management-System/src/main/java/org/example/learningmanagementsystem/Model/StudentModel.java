package org.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class StudentModel {


        @NotEmpty(message = "ID cannot be empty")
        private String id;

        @NotEmpty(message = "Name cannot be empty")
        @Size(min = 4, max = 50, message = "Name must be between 4 and 50 characters")
        private String name;

        @NotNull(message = "GPA cannot be null")
        @PositiveOrZero(message = "GPA must be positive")
        @Max(value = 5, message = "GPA maximum is 5")
        private Double gpa;

        @Email(message = "Must be a valid email format")
        @NotEmpty(message = "Email cannot be empty")
        private String email;

        @NotEmpty(message = "Major cannot be empty")
        private String major;
    }

