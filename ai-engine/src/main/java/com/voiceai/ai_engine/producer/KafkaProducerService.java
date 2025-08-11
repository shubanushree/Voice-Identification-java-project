package com.voiceai.ai_engine.producer;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.core.KafkaTemplate;
import org.springframework.stereotype.Service;

import com.voiceai.ai_engine.model.SpeakerVector;

@Service
public class KafkaProducerService {

    @Autowired
    private KafkaTemplate<String, String> kafkaTemplate;

    public void sendMatchResult(java.util.Optional<SpeakerVector> match) {
        String result = match.map(v -> v.getName() + "," + v.getEmail()).orElse("unknown");
        kafkaTemplate.send("voice_result", result);
    }
}