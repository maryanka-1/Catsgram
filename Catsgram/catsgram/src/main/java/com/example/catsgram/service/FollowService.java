package com.example.catsgram.service;

import com.example.catsgram.dao.FollowDao;
import com.example.catsgram.model.Follow;
import com.example.catsgram.model.Post;
import com.example.catsgram.repository.FollowRepository;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service

public class FollowService {
    private final FollowRepository followRepository;

    public List<Follow> getListFollow(){
        return followRepository.getListFollows();
    }

//    public List<Post> getFollowFeed(String userId, int max){
//        return followRepository.getFollowFeed(userId, max);
//    }
//
//    public boolean subscribe(Follow follow){
//        return followRepository.subscribe(follow.getAuthor(), follow.getFollower());
//    }
}
