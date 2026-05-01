package org.example.learningmanagementsystem.Controller;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.learningmanagementsystem.Api.ApiResponse;
import org.example.learningmanagementsystem.Model.ClubModel;
import org.example.learningmanagementsystem.Service.ClubService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequiredArgsConstructor
@RequestMapping("/api/v1/club")
public class ClubController {
    private final ClubService clubService;

    @GetMapping("/get")
    public ResponseEntity<?> getAll() {
        return ResponseEntity.status(200).body(clubService.getClubs());
    }

    @PostMapping("/add")
    public ResponseEntity<?> add(@RequestBody @Valid ClubModel clubModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        clubService.addClub(clubModel);
        return ResponseEntity.status(201).body(new ApiResponse("Club added successfully"));
    }



    @PutMapping("/update/{id}")
    public ResponseEntity<?> update(@PathVariable String id, @RequestBody @Valid ClubModel clubModel, Errors errors) {
        if (errors.hasErrors()) {
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        boolean isUpdated = clubService.updateClub(id, clubModel);
        if (isUpdated) {
            return ResponseEntity.status(200).body(new ApiResponse("Club updated successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Club ID not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> delete(@PathVariable String id) {
        boolean isDeleted = clubService.deleteClub(id);
        if (isDeleted) {
            return ResponseEntity.status(200).body(new ApiResponse("Club deleted successful"));
        }
        return ResponseEntity.status(404).body(new ApiResponse("Club ID not found"));
    }

    @PutMapping("/register/{id}")
    public ResponseEntity<?> registerMember(@PathVariable String id) {
        boolean success = clubService.registerMember(id);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Member registered successful"));
        }
        return ResponseEntity.status(400).body(new ApiResponse("ID not found or club is full"));
    }




    @PutMapping("/appoint-leader/{id}/{leaderName}")
    public ResponseEntity<?> appointLeader(@PathVariable String id, @PathVariable String leaderName) {
        boolean success = clubService.appointLeader(id, leaderName);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Leader appointed successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Club ID not found"));
    }



    @PutMapping("/close-registration/{id}")
    public ResponseEntity<?> closeRegistration(@PathVariable String id) {
        boolean success = clubService.closeRegistration(id);
        if (success) {
            return ResponseEntity.status(200).body(new ApiResponse("Registration closed successful"));
        }return ResponseEntity.status(404).body(new ApiResponse("Club ID not found"));
    }

    @GetMapping("/category/{category}")
    public ResponseEntity<?> getByCategory(@PathVariable String category) {
        return ResponseEntity.status(200).body(clubService.getByCategory(category));
    }
}
