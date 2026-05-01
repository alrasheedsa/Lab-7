package org.example.learningmanagementsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.learningmanagementsystem.Api.ApiResponse;
import org.example.learningmanagementsystem.Model.CourseModel;
import org.example.learningmanagementsystem.Service.CourseService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;
import java.time.LocalDateTime;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/course")
public class CourseController {

    private final CourseService courseService;
    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(courseService.getCourses());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid CourseModel courseModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        courseService.addCourse(courseModel);
        return ResponseEntity.status(201).body(new ApiResponse("Course added successfully"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid CourseModel courseModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean isUpdated = courseService.updateCourse(id, courseModel);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Course updated successfully"));
        }return ResponseEntity.status(404).body(new ApiResponse("Course ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        boolean isDeleted = courseService.deleteCourse(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Course deleted successfully"));
        }return ResponseEntity.status(404).body(new ApiResponse("Course ID not found"));
    }

    @PutMapping("/increase-capacity/{id}/{extra}")
    public ResponseEntity<?> increaseCapacity(@PathVariable String id, @PathVariable int extra) {
        boolean isIncreased = courseService.increaseCapacity(id, extra);
        if (isIncreased) {
            return ResponseEntity.status(200).body(new ApiResponse("Capacity increased successfully"));
        }return ResponseEntity.status(404).body(new ApiResponse("Course ID not found"));
    }

    @PutMapping("/toggle-status/{id}")
    public ResponseEntity<?> toggleStatus(@PathVariable String id) {
        boolean isToggled = courseService.toggleStatus(id);
        if (isToggled) {
            return ResponseEntity.status(200).body(new ApiResponse("Course status toggle successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Course ID not found"));
    }

    @PutMapping("/assign-instructor/{id}/{name}")
    public ResponseEntity<?> assignInstructor(@PathVariable String id, @PathVariable String name) {
        boolean isAssigned = courseService.assignInstructor(id, name);
        if (isAssigned) {
            return ResponseEntity.status(200).body(new ApiResponse("Instructor assign successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Course ID not found"));
    }

    @GetMapping("/search-time/{time}")
    public ResponseEntity<?> searchTime(@PathVariable LocalDateTime time) {
        return ResponseEntity.status(200).body(courseService.searchByTime(time));
    }
}
