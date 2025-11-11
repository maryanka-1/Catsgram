package com.example.catsgram.service;

import com.example.catsgram.exceptions.FeedNotFoundException;
import com.example.catsgram.model.Feed;
import com.example.catsgram.model.Follow;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import com.example.catsgram.repository.FeedRepository;
import com.example.catsgram.repository.FollowRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Set;

@Slf4j
@RequiredArgsConstructor
@Service
public class FollowService {
    private final FollowRepository followRepository;
    private final UserService userService;
    private final FeedRepository feedRepository;
    private final FeedService feedService;

    public List<Follow> getListFollow() {
        return followRepository.findAll(); //??
    }

    public Follow save(String authorId, String followerId) {
        User follower = userService.findUserById(followerId);
        User author = userService.findUserById(authorId);
        Follow follow = Follow.builder()
                .id(authorId+followerId)
                .author(author)
                .follower(follower)
                .build();
        saveFeed(follower, author);

        return followRepository.save(follow);
    }

    private void saveFeed(User follower, User author) {
        String emailAuthor = author.getEmail();
        Feed existFeed = feedService.findByOwnerId(follower.getId()).orElseGet(() -> {
            Feed feed = Feed.builder()
                    .owner(follower)
                    .friends(Set.of(emailAuthor))
                    .build();
            return feedService.save(feed);
        });
        Set<String> friends = existFeed.getFriends();
        if (friends.contains(emailAuthor)) {
            log.error("It was added early {}", emailAuthor);
            return;
        }
        friends.add(emailAuthor);
        feedService.save(existFeed);
    }

    public boolean unfollow(String author, String follower) {
        try {
            followRepository.findByAuthorIdAndFollowerId(author, follower).ifPresent(follow -> {
                followRepository.deleteById(follow.getId());
            });
            Feed followerFriends = feedService.findByOwnerId(follower).orElseThrow(() -> new FeedNotFoundException("Feed not found"));
            User userAuthor = userService.findUserById(author);
            followerFriends.getFriends().remove(userAuthor.getEmail());
            return true;
        } catch (Exception e) {
            log.error(e.getMessage());
            return false;
        }

    }
}
