package org.example.learningmanagementsystem.Model;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;
import java.time.LocalDateTime;

@Data
@AllArgsConstructor
public class CourseModel {

    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Course name cannot be empty")
    private String name;

    @Size(min = 10, max = 200, message = "Description must be between 10 and 200 characters")
    private String description;

    @Min(value = 10, message = "Course capacity must be at least 10")
    private int capacity;

    @Future(message = "Course time must be in the future")
    @NotEmpty(message = "Course time cannot be null")
    @JsonFormat(timezone = "yyyy/mm/dd")
    private LocalDateTime courseTime;

    @Pattern(regexp = "^(Active|Closed)$", message = "Status must be either 'Active' or 'Closed'")
    private String status;
}
