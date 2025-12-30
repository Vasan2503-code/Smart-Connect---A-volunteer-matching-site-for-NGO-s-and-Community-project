package com.example.VolunteerBackend.volunteerController;

import com.example.VolunteerBackend.Model.Organisation;
import com.example.VolunteerBackend.volunteerService.orgService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Optional;

@CrossOrigin(origins = "*")
@RequestMapping("/organisation")
@RestController
public class orgController {

    private final orgService service;

    @Autowired
    public orgController(orgService service) {
        this.service = service;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerOrg(@RequestBody Organisation org) {
        try {
            Organisation savedOrg = service.registerOrg(org);
            return ResponseEntity.ok(savedOrg);
        } catch (IllegalArgumentException e) {
            // Returns 400 if password missing or name exists
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            // Returns 500 for other server errors
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Server Error: " + e.getMessage());
        }
    }

    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody LoginRequest req) {
        try {
            // 1. Basic Validation
            if (req == null || req.getOrgName() == null || req.getPassword() == null) {
                return ResponseEntity.status(HttpStatus.BAD_REQUEST).body("orgName and password required");
            }

            // 2. Call Service
            Optional<Organisation> maybeOrg = service.authenticate(req.getOrgName(), req.getPassword());

            // 3. Handle Result
            if (maybeOrg.isPresent()) {
                Organisation org = maybeOrg.get();
                LoginResponse resp = new LoginResponse(
                        org.getId(),
                        org.getOrgName(),
                        org.getOrgLocation(),
                        org.getOrgAddress(),
                        org.getOrgType()
                );
                return ResponseEntity.ok(resp);
            } else {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED).body("Invalid credentials");
            }
        } catch (Exception e) {
            // CRUCIAL: This block catches the error and prevents the 500 crash
            e.printStackTrace();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Login Logic Error: " + e.getMessage());
        }
    }

    // --- DTO Classes ---

    public static class LoginRequest {
        private String orgName;
        private String password;

        public LoginRequest() {}

        public String getOrgName() { return orgName; }
        public void setOrgName(String orgName) { this.orgName = orgName; }
        public String getPassword() { return password; }
        public void setPassword(String password) { this.password = password; }
    }

    public static class LoginResponse {
        private int id;
        private String orgName;
        private String orgLocation;
        private String orgAddress;
        private String orgType;

        public LoginResponse(int id, String orgName, String orgLocation, String orgAddress, String orgType) {
            this.id = id;
            this.orgName = orgName;
            this.orgLocation = orgLocation;
            this.orgAddress = orgAddress;
            this.orgType = orgType;
        }

        // Getters needed for JSON serialization
        public int getId() { return id; }
        public String getOrgName() { return orgName; }
        public String getOrgLocation() { return orgLocation; }
        public String getOrgAddress() { return orgAddress; }
        public String getOrgType() { return orgType; }
    }
}