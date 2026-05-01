package org.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

import java.time.LocalDate;

@Data
@AllArgsConstructor
public class ProjectModel {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Project name cannot be empty")
    @Size(min = 5, max = 50, message = "Project name must be between 5 and 50 characters")
    private String name;

    @NotEmpty(message = "Description cannot be empty")
    private String description;

    @FutureOrPresent(message = "Submission date cannot be in the past")
    private LocalDate submissionDate;

    @PositiveOrZero(message = "Votes cannot be negative")
    private int votes;

    @NotNull(message = "Course ID reference is required")
    private int courseId;

    @AssertFalse(message = "isFeatured must be false")
    private boolean isFeatured ;

}
