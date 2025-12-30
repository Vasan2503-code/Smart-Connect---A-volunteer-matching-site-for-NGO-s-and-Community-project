package com.example.VolunteerBackend.volunteerController;
import com.example.VolunteerBackend.Model.Application;
import com.example.VolunteerBackend.Model.User;
import com.example.VolunteerBackend.Model.oppurtunity;
import com.example.VolunteerBackend.volunteerRepo.ApplicationRepository;
import com.example.VolunteerBackend.volunteerRepo.UserRepository;
import com.example.VolunteerBackend.volunteerRepo.oppurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

@CrossOrigin(origins = "*")
@RestController
public class ApplicationController {

    @Autowired
    private ApplicationRepository applicationRepo;

    @Autowired
    private oppurRepo oppurtunityRepo;

    @Autowired
    private UserRepository userRepo;

    @PostMapping("/apply")
    public ResponseEntity<?> createApplication(@RequestBody ApplyRequest request) {
        try {
            oppurtunity opp = oppurtunityRepo.findById(request.opportunityId)
                    .orElseThrow(() -> new RuntimeException("Opportunity not found"));

            User user = userRepo.findByUsername(request.volunteerUsername)
                    .orElseThrow(() -> new RuntimeException("User not found"));

            Application newApp = new Application();
            newApp.setOpportunity(opp);
            newApp.setUser(user);
            newApp.setStatus("Pending");

            applicationRepo.save(newApp);

            return ResponseEntity.ok("Application submitted successfully!");
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @GetMapping("/applicants")
    public ResponseEntity<?> getApplicants(@RequestParam Long oppId) {
        oppurtunity opp = oppurtunityRepo.findById(oppId)
                .orElseThrow(() -> new RuntimeException("Opportunity not found"));

        List<Application> apps = applicationRepo.findByOpportunity(opp);
        List<ApplicantResponse> applicantDetails = apps.stream().map(app -> {
            return new ApplicantResponse(
                    app.getId(),
                    app.getUser().getUsername(),
                    app.getStatus()
            );
        }).collect(Collectors.toList());

        return ResponseEntity.ok(applicantDetails);
    }


    @PostMapping("/applicants/reject/{applicationId}")
    public ResponseEntity<?> rejectApplication(@PathVariable Long applicationId) {
        try {
            // 1. Find the application by its ID
            Application app = applicationRepo.findById(applicationId)
                    .orElseThrow(() -> new RuntimeException("Application not found"));

            // 2. Change the status
            app.setStatus("Rejected");

            // 3. Save the change to the database
            applicationRepo.save(app);

            return ResponseEntity.ok(Map.of("message", "Application Rejected"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }

    @PostMapping("/applicants/approve/{applicationId}")
    public ResponseEntity<?> approveApplication(@PathVariable Long applicationId) {
        try {
            Application app = applicationRepo.findById(applicationId)
                    .orElseThrow(() -> new RuntimeException("Application not found"));

            app.setStatus("Approved");   // MUST match frontend text
            applicationRepo.save(app);

            return ResponseEntity.ok(Map.of("message", "Application Approved"));
        } catch (Exception e) {
            return ResponseEntity.badRequest().body(e.getMessage());
        }
    }
//--------------------------------------------------------------------------------------////
    static class ApplyRequest {
        public Long opportunityId;
        public String volunteerUsername;
    }

    static class ApplicantResponse {
        public Long applicationId;
        public String name;
        public String status;

        public ApplicantResponse(Long applicationId, String name, String status) {
            this.applicationId = applicationId;
            this.name = name;
            this.status = status;
        }
    }
}