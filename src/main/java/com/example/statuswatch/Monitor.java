package com.example.statuswatch;

import jakarta.persistence.*;
import java.time.Instant;

@Entity
@Table(name = "monitors")
public class Monitor {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String name;

    @Column(nullable = false, unique = true)
    private String url;

    @Column(nullable = false)
    private Instant createdAt;

    protected Monitor() { // obligatoire pour JPA
    }

    public Monitor(String name, String url) {
        this.name = name;
        this.url = url;
        this.createdAt = Instant.now();
    }

    public Long getId() { return id; }
    public String getName() { return name; }
    public String getUrl() { return url; }
    public Instant getCreatedAt() { return createdAt; }
}