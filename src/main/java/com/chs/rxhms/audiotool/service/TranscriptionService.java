package com.chs.rxhms.audiotool.service;

import com.chs.rxhms.audiotool.dto.ProcessedAudio;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;

public interface TranscriptionService {
    ProcessedAudio processAudioWithFFmpeg(MultipartFile audioFile) throws IOException, InterruptedException;

    String transcribeAudio(ProcessedAudio processedAudio) throws IOException;

    String detectLanguage(String text);

    String generateEnglishSummary(String text, String detectedLanguage);

    String generateConversationFromSummary(String summary);
}
