package com.voiceai.ai_engine.utils;

import com.voiceai.ai_engine.model.SpeakerVector;
import com.voiceai.ai_engine.repository.SpeakerVectorRepository;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import java.util.Optional;



@Component
public class VoiceMatcher {

    @Autowired
    private SpeakerVectorRepository repository;

    public Optional<SpeakerVector> match(double[] newVector) {
        return repository.findAll().stream()
                .filter(s -> VectorUtils.cosineSimilarity(VectorUtils.fromString(s.getVector()), newVector) > 0.9)
                .findFirst();
    }
}