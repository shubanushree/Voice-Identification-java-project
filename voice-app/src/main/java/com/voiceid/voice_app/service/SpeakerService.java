package com.voiceid.voice_app.service;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.voiceid.voice_app.model.Speaker;
import com.voiceid.voice_app.repository.SpeakerRepository;

@Service
public class SpeakerService {

    @Autowired
    private SpeakerRepository repository;

    public Optional<Speaker> getByVoiceHash(String voiceHash) {
        return repository.findByVoiceHash(voiceHash);
    }

    public Speaker save(Speaker speaker) {
        return repository.save(speaker);
    }
}
