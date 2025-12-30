package com.example.VolunteerBackend.volunteerService;

import com.example.VolunteerBackend.Model.Organisation;
import com.example.VolunteerBackend.volunteerRepo.orgRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.bcrypt.BCryptPasswordEncoder;
import org.springframework.stereotype.Service;

import java.util.Optional;

@Service
public class orgService {

    private final orgRepo repo;
    private final BCryptPasswordEncoder passwordEncoder;

    @Autowired
    public orgService(orgRepo repo, BCryptPasswordEncoder passwordEncoder) {
        this.repo = repo;
        this.passwordEncoder = passwordEncoder;
    }

    public Organisation registerOrg(Organisation org) {
        if (org.getPassword() == null || org.getPassword().trim().isEmpty()) {
            throw new IllegalArgumentException("Password is required for registration.");
        }
        if (repo.existsByOrgName(org.getOrgName())) {
            throw new IllegalArgumentException("Organization name already exists.");
        }
        // Hash the password before saving
        org.setPasswordHash(passwordEncoder.encode(org.getPassword()));
        return repo.save(org);
    }

    public Optional<Organisation> authenticate(String orgName, String rawPassword) {
        // 1. Check if org exists
        Optional<Organisation> maybe = repo.findByOrgName(orgName);
        if (maybe.isEmpty()) return Optional.empty();

        Organisation org = maybe.get();
        String storedHash = org.getPasswordHash();

        // 2. Safety check for data integrity
        if (storedHash == null || storedHash.isEmpty()) return Optional.empty();

        // 3. Verify Password using the bean from SecurityConfig
        boolean matches = passwordEncoder.matches(rawPassword, storedHash);

        return matches ? Optional.of(org) : Optional.empty();
    }

    public Optional<Organisation> findByOrgName(String orgName) {
        return repo.findByOrgName(orgName);
    }
}