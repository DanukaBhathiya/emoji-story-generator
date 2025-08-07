package com.avantrio.emoji_story_generator.controller;

import com.avantrio.emoji_story_generator.request.StoryCreateRequest;
import com.avantrio.emoji_story_generator.request.StoryGetRequest;
import com.avantrio.emoji_story_generator.response.StoryCreateResponse;
import com.avantrio.emoji_story_generator.response.StoryGetResponse;
import org.springframework.web.bind.annotation.CrossOrigin;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;

@RestController
@CrossOrigin("http://localhost:3000")
public class StoryController {

    @PostMapping("/story/create")
    public StoryCreateResponse addStory (@RequestBody StoryCreateRequest storyCreateRequest) {

    }
    @GetMapping("/story/get")
    public StoryGetResponse getStory (@RequestBody StoryGetRequest storyGetRequest) {

    }
}
