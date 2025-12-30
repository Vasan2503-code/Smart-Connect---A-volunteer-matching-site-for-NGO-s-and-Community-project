package com.example.VolunteerBackend.Model;

import jakarta.persistence.*;
import com.fasterxml.jackson.annotation.JsonProperty;

@Entity
@Table(name = "oppurtunity") // Optional: Specify table name
public class oppurtunity {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private long id;

    private String title;
    private String description;

    // Uses @JsonProperty to ensure Jackson maps JSON key 'causeArea' to this field
    @JsonProperty("causeArea")
    @Column(name = "cause_area")
    private String causeArea;

    private String skills;
    private String location;
    private String preference;
    
    @Column(name = "event_date")
    private String eventDate;

    private String organization;

    public long getId() {
        return id;
    }

    public void setId(long id) {
        this.id = id;
    }

    public String getTitle() {
        return title;
    }

    public void setTitle(String title) {
        this.title = title;
    }

    public String getDescription() {
        return description;
    }

    public void setDescription(String description) {
        this.description = description;
    }

    public String getCauseArea() {
        return causeArea;
    }


    public void setCauseArea(String causeArea) {
        this.causeArea = causeArea;
    }

    public String getSkills() {
        return skills;
    }

    public void setSkills(String skills) {
        this.skills = skills;
    }

    public String getLocation() {
        return location;
    }

    public void setLocation(String location) {
        this.location = location;
    }

    public String getPreference() {
        return preference;
    }

    public void setPreference(String preference) {
        this.preference = preference;
    }

    public String getEventDate() {
        return eventDate;
    }

    public void setEventDate(String eventDate) {
        this.eventDate = eventDate;
    }

    public String getOrganization() {
        return organization;
    }

    public void setOrganization(String organization) {
        this.organization = organization;
    }
}