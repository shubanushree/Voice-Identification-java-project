package com.voiceai.ai_engine.model;

import jakarta.persistence.*;

@Entity
public class SpeakerVector {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @Lob
    private String vector;

    public SpeakerVector() {
    }

    // Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getName() { return name; }
    public void setName(String name) { this.name = name; }
    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }
    public String getVector() { return vector; }
    public void setVector(String vector) { this.vector = vector; }
}
