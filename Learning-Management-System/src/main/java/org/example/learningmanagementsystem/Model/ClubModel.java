package org.example.learningmanagementsystem.Model;

import jakarta.validation.constraints.*;
import lombok.AllArgsConstructor;
import lombok.Data;

@Data
@AllArgsConstructor
public class ClubModel {
    @NotEmpty(message = "ID cannot be empty")
    private String id;

    @NotEmpty(message = "Club name cannot be empty")
    private String name;

    @Pattern(regexp = "^(Tech|Art|Sports)$", message = "Category must be Tech, Art, or Sports")
    private String category;

    @Max(value = 100, message = "Club member count cannot exceed 100")
    private int memberCount;

    @NotEmpty(message = "Leader name cannot be empty")
    private String leaderName;

    @AssertTrue(message = "Is open must be True")
    private boolean isOpen ;
}
