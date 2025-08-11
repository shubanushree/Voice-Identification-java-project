package com.voiceid.voice_app.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Speaker {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String email;

    @Column(name = "voice_hash", unique = true)
    private String voiceHash;

    @Column(name = "file_path")
    private String filePath;

    public Speaker() {}

    public Speaker(String name, String email, String voiceHash, String filePath) {
        this.name = name;
        this.email = email;
        this.voiceHash = voiceHash;
        this.filePath = filePath;
    }

    // ✅ Getters and Setters
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getName() { return name; }
    public void setName(String name) { this.name = name; }

    public String getEmail() { return email; }
    public void setEmail(String email) { this.email = email; }

    public String getVoiceHash() { return voiceHash; }
    public void setVoiceHash(String voiceHash) { this.voiceHash = voiceHash; }

    public String getFilePath() { return filePath; }
    public void setFilePath(String filePath) { this.filePath = filePath; }
}
