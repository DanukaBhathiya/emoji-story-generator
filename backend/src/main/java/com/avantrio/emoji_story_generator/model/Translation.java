package com.avantrio.emoji_story_generator.model;

import jakarta.persistence.Entity;
import lombok.Data;
import org.springframework.data.annotation.Id;

@Data
@Entity
public class Translation {
    @Id
    private String storyId;
    private String translation;
    private int votes;
}
