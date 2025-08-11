package com.voiceid.voice_app.controller;

import java.io.File;
import java.io.FileInputStream;
import java.io.IOException;
import java.nio.file.Files;
import java.util.Optional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.http.ResponseEntity;
import org.springframework.util.DigestUtils;
import org.springframework.util.StringUtils;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;
import org.springframework.web.multipart.MultipartFile;

import com.voiceid.voice_app.model.Speaker;
import com.voiceid.voice_app.service.SpeakerService;

@RestController
@RequestMapping("/api/voice")
public class VoiceController {

    @Autowired
    private SpeakerService speakerService;

    @Value("${upload.directory}")
    private String uploadDirectory;

    @PostMapping("/upload")
    public ResponseEntity<?> uploadVoice(@RequestParam("file") MultipartFile file) throws IOException {
        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".wav")) {
            return ResponseEntity.badRequest().body("Only .wav files are allowed.");
        }

        // Save the uploaded file temporarily
        File temp = File.createTempFile("voice_", ".wav");
        file.transferTo(temp);

        // Compute MD5 hash
        String hash;
        try (FileInputStream fis = new FileInputStream(temp)) {
            hash = DigestUtils.md5DigestAsHex(fis);
        }

        // ✅ Look up speaker from database using hash
        Optional<Speaker> existing = speakerService.getByVoiceHash(hash);
        if (existing.isPresent()) {
            // ✅ Return full Speaker info (name, email, etc.)
            return ResponseEntity.ok(existing.get());
        } else {
            return ResponseEntity.status(404).body("Unknown voice. Please register.");
        }
    }

    @PostMapping("/register")
    public ResponseEntity<?> register(
            @RequestParam("file") MultipartFile file,
            @RequestParam("name") String name,
            @RequestParam("email") String email) throws IOException {

        if (file.isEmpty() || !file.getOriginalFilename().endsWith(".wav")) {
            return ResponseEntity.badRequest().body("Only .wav files are allowed.");
        }

        // Read file once for both hash and saving
        byte[] bytes = file.getBytes();

        // Compute hash
        String hash = DigestUtils.md5DigestAsHex(bytes);

        // Check if already registered
        if (speakerService.getByVoiceHash(hash).isPresent()) {
            return ResponseEntity.status(409).body("This voice is already registered.");
        }

        // Ensure upload directory exists
        File uploadDir = new File(uploadDirectory);
        if (!uploadDir.exists()) uploadDir.mkdirs();

        // Save file with hash prefix
        String filename = StringUtils.cleanPath(file.getOriginalFilename());
        String storedPath = uploadDirectory + File.separator + hash + "_" + filename;
        Files.write(new File(storedPath).toPath(), bytes);

        // Save speaker in DB
        Speaker speaker = new Speaker(name, email, hash, storedPath);
        speakerService.save(speaker);

        return ResponseEntity.ok("Registered successfully.");
    }
}
