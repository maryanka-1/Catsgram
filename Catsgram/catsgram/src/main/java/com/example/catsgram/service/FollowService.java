package com.example.catsgram.service;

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
                .author(author)
                .follower(follower)
                .build();
        saveFeed(follower, author);
        saveFeed(author, follower);

        return followRepository.save(follow);
    }

    private void saveFeed(User follower, User author) {
        Feed existFeed = feedRepository.findByOwnerId(follower.getId()).orElseGet(() -> {
            Feed feed = Feed.builder()
                    .owner(follower)
                    .friends(List.of(author.getEmail()))
                    .build();
            return feedRepository.save(feed);
        });
        existFeed.getFriends().add(author.getEmail());
        feedRepository.save(existFeed);
    }

    public boolean unfollow(String author, String follower) {
        try{
            followRepository.findByAuthorIdAndFollowerId(author, follower).ifPresent(follow -> {
                followRepository.deleteById(follow.getId());
            });
//удалить из списка friends(email)
            return true;
        } catch (Exception e){
            log.error(e.getMessage());
            return false;
        }

    }
}
