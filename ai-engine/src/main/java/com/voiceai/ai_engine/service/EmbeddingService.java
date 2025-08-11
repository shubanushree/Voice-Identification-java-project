package com.voiceai.ai_engine.service;

import java.io.ByteArrayInputStream;
import java.util.ArrayList;
import java.util.List;

import javax.sound.sampled.AudioFormat;
import javax.sound.sampled.AudioInputStream;

import org.springframework.stereotype.Service;

import be.tarsos.dsp.AudioDispatcher;
import be.tarsos.dsp.AudioEvent;
import be.tarsos.dsp.AudioProcessor;
import be.tarsos.dsp.io.TarsosDSPAudioFormat;
import be.tarsos.dsp.io.UniversalAudioInputStream;
import be.tarsos.dsp.mfcc.MFCC;

@Service
public class EmbeddingService {

    public double[] extractEmbedding(byte[] voiceBytes) {
        try {
            // Define PCM audio format: 44.1kHz, 16-bit, mono, signed, little-endian
            AudioFormat format = new AudioFormat(44100, 16, 1, true, false);

            // Wrap byte array into AudioInputStream
            ByteArrayInputStream bais = new ByteArrayInputStream(voiceBytes);
            AudioInputStream audioInputStream = new AudioInputStream(
                    bais,
                    format,
                    voiceBytes.length / format.getFrameSize()
            );

            // Convert to TarsosDSP format
            TarsosDSPAudioFormat tarsosFormat = new TarsosDSPAudioFormat(
                    format.getSampleRate(),
                    format.getSampleSizeInBits(),
                    format.getChannels(),
                    true,
                    false
            );
            UniversalAudioInputStream universalStream = new UniversalAudioInputStream(audioInputStream, tarsosFormat);

            // Create dispatcher from input stream
            AudioDispatcher dispatcher = new AudioDispatcher(universalStream, 1024, 512);

            // MFCC config: window size 1024, sample rate 44.1kHz
            MFCC mfcc = new MFCC(1024, 44100, 13, 30, 300, 3000);
            List<float[]> mfccList = new ArrayList<>();

            // Process and collect MFCCs
            dispatcher.addAudioProcessor(mfcc);
            dispatcher.addAudioProcessor(new AudioProcessor() {
                @Override
                public boolean process(AudioEvent audioEvent) {
                    mfccList.add(mfcc.getMFCC());
                    return true;
                }

                @Override
                public void processingFinished() {
                    // no-op
                }
            });

            dispatcher.run(); // blocking call

            return average(mfccList);
        } catch (Exception e) { // for debug
            // for debug
            return new double[13]; // return zeros on failure
        }
    }

    private double[] average(List<float[]> mfccList) {
        double[] avg = new double[13];
        if (mfccList.isEmpty()) return avg;

        for (float[] mfcc : mfccList) {
            for (int i = 0; i < 13; i++) {
                avg[i] += mfcc[i];
            }
        }

        for (int i = 0; i < 13; i++) {
            avg[i] /= mfccList.size();
        }

        return avg;
    }
}
