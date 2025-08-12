package com.chs.rxhms.chatbot.service;

import com.chs.rxhms.chatbot.entity.BotResponse;
import com.chs.rxhms.chatbot.repository.BotResponseRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class BotResponseService {

    private final BotResponseRepository repository;

    public List<BotResponse> getAllResponses() {
        return repository.findAll();
    }

    public List<BotResponse> getResponsesByType(String type) {
        return repository.findByType(type);
    }

    public BotResponse saveResponse(BotResponse response) {
        return repository.save(response);
    }
}
