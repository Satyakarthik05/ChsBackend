package com.chs.rxhms.chatbot.service;

import com.chs.rxhms.chatbot.dto.QuestionDTO;
import com.chs.rxhms.chatbot.entity.Question;
import com.chs.rxhms.chatbot.repository.QuestionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
public class QuestionService {

    private final QuestionRepository questionRepository;

    @Transactional
    public void saveAllQuestions(List<QuestionDTO> questionDTOs) {
        questionRepository.deleteAll();
        saveQuestionsRecursive(questionDTOs, null);
    }

    private void saveQuestionsRecursive(List<QuestionDTO> questionDTOs, Question parent) {
        for (QuestionDTO dto : questionDTOs) {
            Question question = new Question();
            question.setText(dto.getText());
            question.setLevel(dto.getLevel());
            question.setRoot(dto.isRoot());
            question.setParent(parent);

            Question saved = questionRepository.save(question);

            if (dto.getChildren() != null && !dto.getChildren().isEmpty()) {
                saveQuestionsRecursive(dto.getChildren(), saved);
            }
        }
    }

    public List<QuestionDTO> getAllQuestions() {
        List<Question> rootQuestions = questionRepository.findByParentIsNull();
        List<QuestionDTO> dtos = new ArrayList<>();
        for (Question root : rootQuestions) {
            dtos.add(convertToDTO(buildQuestionTree(root)));
        }
        return dtos;
    }

    private Question buildQuestionTree(Question question) {
        List<Question> children = questionRepository.findByParentId(question.getId());
        for (Question child : children) {
            buildQuestionTree(child);
        }
        question.setChildren(children);
        return question;
    }

    private QuestionDTO convertToDTO(Question question) {
        QuestionDTO dto = new QuestionDTO();
        dto.setId(question.getId());
        dto.setText(question.getText());
        dto.setLevel(question.getLevel());
        dto.setRoot(question.isRoot());
        dto.setParentId(question.getParent() != null ? question.getParent().getId() : null);

        List<QuestionDTO> childDTOs = new ArrayList<>();
        for (Question child : question.getChildren()) {
            childDTOs.add(convertToDTO(child));
        }
        dto.setChildren(childDTOs);

        return dto;
    }
}
