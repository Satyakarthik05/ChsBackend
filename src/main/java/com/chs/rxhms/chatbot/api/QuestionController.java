package com.chs.rxhms.chatbot.api;

import com.chs.rxhms.chatbot.dto.QuestionDTO;
import com.chs.rxhms.chatbot.service.QuestionService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/questions")
@RequiredArgsConstructor
public class QuestionController {

    private final QuestionService questionService;

    @PostMapping("/save")
    public void saveQuestions(@RequestBody List<QuestionDTO> questions) {
        questionService.saveAllQuestions(questions);
    }

    @GetMapping
    public List<QuestionDTO> getAllQuestions() {
        return questionService.getAllQuestions();
    }
}
