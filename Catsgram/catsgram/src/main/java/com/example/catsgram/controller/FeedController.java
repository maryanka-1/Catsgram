package com.example.catsgram.controller;

import com.example.catsgram.model.Post;
import com.example.catsgram.service.FeedService;
import com.example.catsgram.service.FollowService;
import com.example.catsgram.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RequiredArgsConstructor
@RestController
@RequestMapping("/feed")
public class FeedController {
    private final FeedService feedService;
//    private final FollowService followService;
//    private final PostService postService;//??

    @GetMapping("/owner/{userId}")
    public List<Post> getFeed(@PathVariable String userId,
                              @RequestParam(defaultValue = "20") int size){
        return feedService.getFeed(userId, size);
    }

//    @GetMapping("/{userId}/posts")
//    public List<Post> getFeed(@PathVariable String userId,
//                              @RequestParam(defaultValue = "desc") String sort,
//                              @RequestParam(defaultValue = "20") int size){
//        return followService.getFollowUsersPosts(userId, sort, size);
//    }


}
