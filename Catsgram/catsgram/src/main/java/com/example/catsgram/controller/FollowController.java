package com.example.catsgram.controller;

import com.example.catsgram.model.Follow;
import com.example.catsgram.service.FollowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
public class FollowController {
    private final FollowService followService;

//    @GetMapping("/feed")
//    public List<Post> getFeed(@RequestParam ("id") String userId,
//                              @RequestParam(value = "max", defaultValue = "10") int max){
//        return followService.getFollowFeed(userId, max);
//    }
//
//    @PostMapping("/subscribe")
//    public boolean subscribe(@RequestBody Follow follow){
//        return followService.subscribe(follow);
//    }

    @GetMapping("/feeds")
    public List<Follow> getAllFollow(){
        return followService.getListFollow();
    }
}
