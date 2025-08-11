package com.voiceid.voice_app.repository;

import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.voiceid.voice_app.model.Speaker;

public interface SpeakerRepository extends JpaRepository<Speaker, Long> {
    Optional<Speaker> findByVoiceHash(String voiceHash);
}