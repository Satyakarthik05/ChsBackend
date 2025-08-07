package com.chs.rxhms.audiotool.service.impl;

import com.chs.rxhms.audiotool.dto.ProcessedAudio;
import com.chs.rxhms.audiotool.service.TranscriptionService;
import com.fasterxml.jackson.databind.JsonNode;
import com.fasterxml.jackson.databind.ObjectMapper;
import com.fasterxml.jackson.databind.node.ArrayNode;
import com.fasterxml.jackson.databind.node.ObjectNode;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.core.io.ByteArrayResource;
import org.springframework.http.*;
import org.springframework.stereotype.Service;
import org.springframework.util.LinkedMultiValueMap;
import org.springframework.util.MultiValueMap;
import org.springframework.web.client.RestTemplate;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.concurrent.TimeUnit;

@Service
public class TranscriptionServiceImpl implements TranscriptionService {

    @Override
    public ProcessedAudio processAudioWithFFmpeg(MultipartFile audioFile) throws IOException, InterruptedException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'processAudioWithFFmpeg'");
    }

    @Override
    public String transcribeAudio(ProcessedAudio processedAudio) throws IOException {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'transcribeAudio'");
    }

    @Override
    public String detectLanguage(String text) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'detectLanguage'");
    }

    @Override
    public String generateEnglishSummary(String text, String detectedLanguage) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generateEnglishSummary'");
    }

    @Override
    public String generateConversationFromSummary(String summary) {
        // TODO Auto-generated method stub
        throw new UnsupportedOperationException("Unimplemented method 'generateConversationFromSummary'");
    }
}
