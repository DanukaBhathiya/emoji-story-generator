package com.avantrio.emoji_story_generator.service;

import com.avantrio.emoji_story_generator.repository.EmojiStory;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

@Service
public class StoryService {

    @Autowired
    private EmojiStory emojiStory;
}
