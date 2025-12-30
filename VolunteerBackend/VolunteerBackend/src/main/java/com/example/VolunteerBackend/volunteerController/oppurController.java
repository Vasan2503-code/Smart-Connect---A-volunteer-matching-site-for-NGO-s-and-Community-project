package com.example.VolunteerBackend.volunteerController;
import com.example.VolunteerBackend.Model.oppurtunity;
import com.example.VolunteerBackend.volunteerService.oppurService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
@RestController
@RequestMapping("/oppurtunity")
@CrossOrigin(origins = "*")
public class oppurController {

    @Autowired
    oppurService service;


    @GetMapping("/getIdea")
    public List<oppurtunity> GetOppurtunity(
            @RequestParam(required = false) String location,
            @RequestParam(required = false) String causeAreas,
            @RequestParam(required = false) String skills,
            @RequestParam(required = false) String preference,
            @RequestParam(required = false) String eventDate,
            @RequestParam(required = false) String organization
    ) {
        if (location != null && !location.isEmpty()) {
            return service.GetOppurtunityByLocation(location);
        } else if (causeAreas != null && !causeAreas.isEmpty()) {
            return service.GetOppurtunityByCauseArea(causeAreas);
        } else if (skills != null && !skills.isEmpty()) {
            return service.GetOppurtunityBySkills(skills);
        } else if (preference != null && !preference.isEmpty()) {
            return service.GetOppurtunityByPreference(preference);
        } else if (eventDate != null && !eventDate.isEmpty()) {
            return service.GetOppurtunityByDate(eventDate);
        } else if (organization != null && !organization.isEmpty()) {
            return service.GetOrganization(organization);
        }
        return service.GetOppurtunity();
    }

    @PostMapping("/postIdea")
    public ResponseEntity<?> createOppurtunity(@RequestBody oppurtunity oppur) {
        try {
            oppurtunity saved = service.createOppurtunity(oppur);
            return ResponseEntity.status(HttpStatus.CREATED).body(saved);
        } catch (IllegalArgumentException e) {
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(e.getMessage());
        } catch (Exception e) {
            e.printStackTrace(); // full error in console
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body("Error saving opportunity: " + e.getMessage());
        }
    }

    @GetMapping("/opportunity/{id}")
    public ResponseEntity<oppurtunity> getOpportunityDetails(@PathVariable Long id) {
        // The service method is now available to find the single record
        java.util.Optional<oppurtunity> opportunity = service.findOpportunityById(id);

        if (opportunity.isPresent()) {
            // Returns 200 OK with the JSON data for the single opportunity
            return ResponseEntity.ok(opportunity.get());
        } else {
            // Returns 404 Not Found if the ID doesn't exist
            return ResponseEntity.notFound().build();
        }
    }
}

