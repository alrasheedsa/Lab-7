package org.example.learningmanagementsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.learningmanagementsystem.Api.ApiResponse;
import org.example.learningmanagementsystem.Model.StudentModel;
import org.example.learningmanagementsystem.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/student")
public class StudentController {

    private final StudentService studentService;


        @GetMapping("/get")
        public ResponseEntity<?> getAll() {
            return ResponseEntity.status(200).body(studentService.getAllStudents());
        }

        @PostMapping("/add")
        public ResponseEntity<?> add(@RequestBody @Valid StudentModel student, Errors errors) {
            if (errors.hasErrors()) {
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }
            studentService.addStudent(student);
            return ResponseEntity.status(201).body(new ApiResponse("Student added"));
        }

        @PutMapping("/update/{id}")
        public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid StudentModel student, Errors errors) {

            if (errors.hasErrors()){
                return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
            }
            if (studentService.updateStudent(id, student)){
                return ResponseEntity.status(200).body(new ApiResponse("Student updated"));
            }
            return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
        }

        @DeleteMapping("/delete/{id}")
        public ResponseEntity<?> delete(@PathVariable String id) {
            if (studentService.deleteStudent(id)){
                return ResponseEntity.status(200).body(new ApiResponse("Student deleted"));
        }
            return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
        }

        @PutMapping("/update-gpa/{id}/{newGpa}")
        public ResponseEntity<?> updateGPA(@PathVariable String id, @PathVariable Double newGpa) {
            if (studentService.updateGPA(id, newGpa)) {
                return ResponseEntity.status(200).body(new ApiResponse("GPA updated"));
            }
            return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
        }

        @PutMapping("/change-major/{id}/{newMajor}")
        public ResponseEntity<?> changeMajor(@PathVariable String id, @PathVariable String newMajor) {
            if (studentService.changeMajor(id, newMajor)) {
                return ResponseEntity.status(200).body(new ApiResponse("Major changed"));
            }
            return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
        }

        @PutMapping("/graduate/{id}")
        public ResponseEntity<?> graduate(@PathVariable String id) {
            if (studentService.graduate(id)) {
                return ResponseEntity.status(200).body(new ApiResponse("Student status iss Graduated"));
            }
            return ResponseEntity.status(400).body(new ApiResponse("ID not found"));
        }

        @GetMapping("/top-performers")
        public ResponseEntity<?> getTop() {
            return ResponseEntity.status(200).body(studentService.getTopPerformers());
        }

}
