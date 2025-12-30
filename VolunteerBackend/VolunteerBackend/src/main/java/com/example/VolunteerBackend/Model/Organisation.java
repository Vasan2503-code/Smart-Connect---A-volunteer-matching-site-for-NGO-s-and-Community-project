package com.example.VolunteerBackend.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;


@Setter
@Getter
@Entity
@Table(name =  "organisation")
public class Organisation {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    int id;

    // LOGIN ID: orgName now acts as the unique identifier/username
    @Column(name = "org_name", unique = true, nullable = false)
    String orgName;

    // PASSWORD
    @Column(name = "password_hash", nullable = false)
    String passwordHash;

    @Transient // Not saved to the database; used only to receive raw password
    String password;

    // Existing fields
    @Column(name = "org_location")
    String orgLocation;

    @Column(name = "org_address")
    String orgAddress;

    @Column(name = "org_type")
    String orgType;

    // Constructor updated (removed username, kept orgName and passwordHash)
    public Organisation(int id, String orgName, String passwordHash, String orgLocation, String orgAddress, String type) {
        this.id = id;
        this.orgName = orgName;
        this.passwordHash = passwordHash;
        this.orgLocation = orgLocation;
        this.orgAddress = orgAddress;
        orgType = type;
    }

    public Organisation(){}
}