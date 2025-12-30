package com.example.VolunteerBackend.volunteerService;

import com.example.VolunteerBackend.Model.oppurtunity;
import com.example.VolunteerBackend.volunteerRepo.oppurRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;
import java.util.Optional;


import java.util.List;


@Service
public class oppurService {

    @Autowired
    private oppurRepo repository;

    public oppurtunity createOppurtunity(oppurtunity oppur) {
        return repository.save(oppur);
    }

    public List<oppurtunity> GetOppurtunity() {
        return repository.findAll();
    }
    public List<oppurtunity> GetOppurtunityByLocation(String location) {
        return repository.findByLocation(location);
    }

    public List<oppurtunity> GetOppurtunityByCauseArea(String causeArea) {
        return repository.findByCauseArea(causeArea);
    }

    public List<oppurtunity> GetOppurtunityBySkills(String skills) {
        return repository.findBySkills(skills);
    }


    public List<oppurtunity> GetOppurtunityByPreference(String preference) {
        return repository.findByPreference(preference);
    }


    public List<oppurtunity> GetOppurtunityByDate(String eventDate) {
        return repository.findByEventDate(eventDate);
    }


    public List<oppurtunity> GetOrganization(String organization) {
        return repository.findByOrganization(organization);
    }

    public Optional<oppurtunity> findOpportunityById(Long id){
        return repository.findById(id);
    }
}

