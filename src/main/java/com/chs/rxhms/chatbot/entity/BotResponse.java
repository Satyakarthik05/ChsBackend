package com.chs.rxhms.chatbot.entity;

import jakarta.persistence.*;
import lombok.*;

@Entity
@Table(name = "nric_bot_responses")
@Getter
@Setter
@NoArgsConstructor
@AllArgsConstructor
@Builder
public class BotResponse {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private String type; // welcome, option_prompt, intermediate, end

    @Column(nullable = false, columnDefinition = "TEXT")
    private String text;
}
