package com.chs.rxhms.chatbot.repository;

import com.chs.rxhms.chatbot.entity.Question;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface QuestionRepository extends JpaRepository<Question, String> {
    List<Question> findByParentIsNull();
    List<Question> findByParentId(String parentId);
}
