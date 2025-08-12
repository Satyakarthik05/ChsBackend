package com.chs.rxhms.chatbot.repository;

import com.chs.rxhms.chatbot.entity.BotResponse;
import org.springframework.data.jpa.repository.JpaRepository;
import java.util.List;

public interface BotResponseRepository extends JpaRepository<BotResponse, Long> {
    List<BotResponse> findByType(String type);
}
