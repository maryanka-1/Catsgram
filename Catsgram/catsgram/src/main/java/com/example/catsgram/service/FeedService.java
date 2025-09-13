package com.example.catsgram.service;


import com.example.catsgram.exceptions.PostNotFoundException;
import com.example.catsgram.model.Feed;
import com.example.catsgram.model.Post;
import com.example.catsgram.repository.FeedRepository;
import com.example.catsgram.repository.PostRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;

import java.util.Collection;
import java.util.Collections;
import java.util.List;
import java.util.stream.Collectors;

@RequiredArgsConstructor
@Service
public class FeedService {
    private final FeedRepository feedRepository;
    private final PostRepository repository;

    public List<Post> getFeed(String userId, int size) {
        Feed feed = feedRepository.findByOwnerId(userId)
                .orElseThrow(() -> new IllegalArgumentException("user not found"));
        if (feed.getFriends().isEmpty()) {
            return Collections.emptyList();
        }
        return repository.findByAuthorEmailIn(feed.getFriends(), PageRequest.of(0,size))
                .getContent();
    }
}
