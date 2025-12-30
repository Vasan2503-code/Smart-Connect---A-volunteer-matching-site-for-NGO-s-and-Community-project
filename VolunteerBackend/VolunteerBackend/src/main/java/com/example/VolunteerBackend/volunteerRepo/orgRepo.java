package com.example.VolunteerBackend.volunteerRepo;

import com.example.VolunteerBackend.Model.Organisation;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;


@Repository
public interface orgRepo extends JpaRepository<Organisation, Integer> {
    Optional<Organisation> findByOrgName(String orgName);
    boolean existsByOrgName(String orgName);

}