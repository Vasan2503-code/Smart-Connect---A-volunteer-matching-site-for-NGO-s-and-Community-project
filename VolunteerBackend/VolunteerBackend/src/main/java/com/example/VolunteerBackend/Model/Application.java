package com.example.VolunteerBackend.Model;

import jakarta.persistence.*;
import lombok.Getter;
import lombok.Setter;

@Setter
@Getter
@Entity
@Table(name = "applications") // New table in your database
public class Application {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @ManyToOne
    @JoinColumn(name = "opportunity_id", nullable = false)
    private oppurtunity opportunity;
    @ManyToOne
    @JoinColumn(name = "volunteer_id", nullable = false)
    private User user;

    @Column(name = "status")
    private String status;

    public Application() {
    }

    public Application(String status, User user, oppurtunity opportunity) {
        this.status = status;
        this.user = user;
        this.opportunity = opportunity;
    }
}