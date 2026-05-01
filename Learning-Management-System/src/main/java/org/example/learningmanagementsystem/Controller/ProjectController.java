package org.example.learningmanagementsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.learningmanagementsystem.Api.ApiResponse;
import org.example.learningmanagementsystem.Model.ProjectModel;
import org.example.learningmanagementsystem.Service.ProjectService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDate;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/project")
public class ProjectController {

    private final ProjectService projectService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(projectService.getProjects());
    }



    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid ProjectModel projectModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        projectService.addProject(projectModel);
        return ResponseEntity.status(201).body(new ApiResponse("Project added successful"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid ProjectModel projectModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean isUpdated = projectService.updateProject(id, projectModel);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Project updated successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        boolean isDeleted = projectService.deleteProject(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Project deleted successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }






    @PutMapping("/vote/{id}")
    public ResponseEntity<?> addVote(@PathVariable String id) {
        boolean success = projectService.addVote(id);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Vote added successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }



    @PutMapping("/extend-deadline/{id}/{newDate}")
    public ResponseEntity<?> extendDeadline(@PathVariable String id, @PathVariable LocalDate newDate) {
        boolean success = projectService.extendDeadline(id, newDate);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Deadline extended successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }

    @PutMapping("/mark-featured/{id}")
    public ResponseEntity<?> markFeatured(@PathVariable String id) {
        boolean success = projectService.markFeatured(id);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Project is now featured"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }

    @PutMapping("/reset/{id}")
    public ResponseEntity<?> resetProject(@PathVariable String id) {
        boolean success = projectService.resetProject(id);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Project reset successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Project ID not found"));
    }
}
