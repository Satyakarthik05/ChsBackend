package com.chs.rxhms.chatbot.entity;

import jakarta.persistence.*;
import lombok.Data;
import org.hibernate.annotations.GenericGenerator;

import java.util.ArrayList;
import java.util.List;

@Entity
@Table(name = "nri_question")
@Data
public class Question {

    @Id
    @GeneratedValue(generator = "uuid2")
    @GenericGenerator(name = "uuid2", strategy = "org.hibernate.id.UUIDGenerator")
    @Column(name = "id", columnDefinition = "VARCHAR(36)")
    private String id;

    @Column(name = "text", length = 1000)
    private String text;

    @Column(name = "level")
    private int level;

    @Column(name = "is_root")
    private boolean isRoot;

    @ManyToOne
    @JoinColumn(name = "parent_id")
    private Question parent;

    @OneToMany(mappedBy = "parent", cascade = CascadeType.ALL, orphanRemoval = true)
    private List<Question> children = new ArrayList<>();
}
