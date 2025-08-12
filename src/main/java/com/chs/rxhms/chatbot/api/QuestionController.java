package com.chs.rxhms.chatbot.api;

import com.chs.rxhms.chatbot.dto.QuestionDTO;
import com.chs.rxhms.chatbot.entity.BotResponse;
import com.chs.rxhms.chatbot.service.BotResponseService;
import com.chs.rxhms.chatbot.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;
    private final BotResponseService botResponseService;

    @PostMapping("/questions/save")
    public void saveQuestions(@RequestBody List<QuestionDTO> questions) {
        questionService.saveAllQuestions(questions);
    }

    @GetMapping("/questions")
    public List<QuestionDTO> getAllQuestions() {
        return questionService.getAllQuestions();
    }

    // ---------- Bot Response APIs ----------
    @GetMapping("/bot/responses")
    public List<BotResponse> getAllResponses() {
        return botResponseService.getAllResponses();
    }

    @GetMapping("/bot/responses/{type}")
    public List<BotResponse> getResponsesByType(@PathVariable String type) {
        return botResponseService.getResponsesByType(type);
    }

    @PostMapping("/bot/responses")
    public BotResponse saveResponse(@RequestBody BotResponse response) {
        return botResponseService.saveResponse(response);
    }
}
