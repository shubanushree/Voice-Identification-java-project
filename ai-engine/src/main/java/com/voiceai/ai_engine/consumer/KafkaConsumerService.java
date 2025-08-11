package com.voiceai.ai_engine.consumer;

import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.kafka.annotation.KafkaListener;
import org.springframework.stereotype.Service;

import com.voiceai.ai_engine.model.SpeakerVector;
import com.voiceai.ai_engine.producer.KafkaProducerService;
import com.voiceai.ai_engine.service.EmbeddingService;
import com.voiceai.ai_engine.utils.VoiceMatcher;

@Service
public class KafkaConsumerService {

    @Autowired
    private EmbeddingService embeddingService;

    @Autowired
    private VoiceMatcher voiceMatcher;

    @Autowired
    private KafkaProducerService producerService;

    @KafkaListener(topics = "voice_upload", groupId = "ai-engine")
    public void consume(byte[] voiceBytes) {
        double[] newVector = embeddingService.extractEmbedding(voiceBytes);
        Optional<SpeakerVector> match = voiceMatcher.match(newVector);
        producerService.sendMatchResult(match);
    }
}
