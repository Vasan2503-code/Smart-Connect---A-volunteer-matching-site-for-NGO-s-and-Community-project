package com.example.VolunteerBackend.volunteerRepo;

import com.example.VolunteerBackend.Model.Application;
import com.example.VolunteerBackend.Model.oppurtunity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface ApplicationRepository extends JpaRepository<Application, Long> {

    // Finds all applications for a specific opportunity
    List<Application> findByOpportunity(oppurtunity opp);
}