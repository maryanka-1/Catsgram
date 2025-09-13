package com.example.catsgram.controller;

import com.example.catsgram.model.Follow;
import com.example.catsgram.model.User;
import com.example.catsgram.service.FollowService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/follows")
public class FollowController {
    private final FollowService followService;

    @DeleteMapping
    public boolean deleteFollow(@RequestParam String author,
                                     @RequestParam String follower){
        return followService.unfollow(author, follower);
    }

    @PostMapping
    public Follow follow(@RequestParam String author,
                         @RequestParam String follower){
        return followService.save(author,follower);
    }
}
