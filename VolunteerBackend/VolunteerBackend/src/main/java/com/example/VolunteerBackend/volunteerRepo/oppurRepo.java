package com.example.VolunteerBackend.volunteerRepo;


import com.example.VolunteerBackend.Model.oppurtunity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;


@Repository
public interface oppurRepo extends JpaRepository<oppurtunity, Long> {

    List<oppurtunity> findByLocation(String location);

    List<oppurtunity> findByCauseArea(String causeArea);

    List<oppurtunity> findBySkills(String skills);

    List<oppurtunity> findByPreference(String preference);

    List<oppurtunity> findByEventDate(String eventDate);

    List<oppurtunity> findByOrganization(String organization);
}


