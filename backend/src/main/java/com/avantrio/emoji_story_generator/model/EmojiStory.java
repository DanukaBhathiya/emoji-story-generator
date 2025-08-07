package com.avantrio.emoji_story_generator.model;

import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.data.annotation.Id;

import java.util.Date;

@Data
@Entity
public class EmojiStory {
    @Id
    private String id;
    private String emojiSequence;
    private String translation;
    private String authorNickname;
    private int likes;
    private Date createdAt;
}
