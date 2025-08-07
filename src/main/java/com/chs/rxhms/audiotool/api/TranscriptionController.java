package com.chs.rxhms.audiotool.api;

import com.chs.rxhms.audiotool.dto.ProcessedAudio;
import com.chs.rxhms.audiotool.service.TranscriptionService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api")
@CrossOrigin(origins = "*")
public class TranscriptionController {

    private final TranscriptionService transcriptionService;
    private final ObjectMapper objectMapper = new ObjectMapper();

    public TranscriptionController(TranscriptionService transcriptionService) {
        this.transcriptionService = transcriptionService;
    }

    @PostMapping("/transcribe")
    public ResponseEntity<?> transcribeAudio(@RequestPart("audio") MultipartFile audioFile) {
        if (audioFile.isEmpty()) {
            return ResponseEntity.badRequest().body(createErrorResponse("No audio file provided"));
        }

        if (audioFile.getSize() > 25 * 1024 * 1024) {
            return ResponseEntity.status(HttpStatus.PAYLOAD_TOO_LARGE)
                    .body(createErrorResponse("File size too large. Maximum 25MB allowed."));
        }

        try {
            ProcessedAudio processedAudio = transcriptionService.processAudioWithFFmpeg(audioFile);
            String transcriptionText = transcriptionService.transcribeAudio(processedAudio);

            if (transcriptionText == null || transcriptionText.trim().isEmpty()) {
                return ResponseEntity.badRequest().body(createErrorResponse("No speech detected in the audio file"));
            }

            String detectedLanguage = transcriptionService.detectLanguage(transcriptionText);
            String summary = transcriptionService.generateEnglishSummary(transcriptionText, detectedLanguage);
            String conversation = transcriptionService.generateConversationFromSummary(summary);

            Map<String, Object> response = new HashMap<>();
            response.put("transcription", transcriptionText);
            response.put("summary", summary);
            response.put("conversation", conversation);

            return ResponseEntity.ok(response);

        } catch (IOException e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Failed to process audio file: " + e.getMessage()));
        } catch (InterruptedException e) {
            Thread.currentThread().interrupt();
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Audio processing interrupted: " + e.getMessage()));
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR)
                    .body(createErrorResponse("Error processing audio: " + e.getMessage()));
        }
    }

    private JsonNode createErrorResponse(String message) {
        return objectMapper.valueToTree(Map.of("error", message));
    }
}
