package com.example.catsgram.controller;

import com.example.catsgram.model.Post;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;
@RequestMapping("/feed")
public class FeedController {
    //    @PostMapping("/feed/friends")//а что мы тут хотим? и что должны в строке передать?
//    public List<Post> getPostFriends(@RequestBody String string) throws JsonProcessingException {
//        String str = objectMapper.readValue(string, String.class);
//        Feed feed = objectMapper.readValue(str, Feed.class);
//        return postService.getFeed(feed);
//    }

    @GetMapping("/owner/{userId}")
    public List<Post> getFeed(@PathVariable String userId,
                              @RequestParam(defaultValue = "desc") String sort,
                              @RequestParam(defaultValue = "20") int size){
        return feedService.getFeed(userId, sort, size);
    }

    @GetMapping("/{userId}/posts")
    public List<Post> getFeed(@PathVariable String userId,
                              @RequestParam(defaultValue = "desc") String sort,
                              @RequestParam(defaultValue = "20") int size){
        return followService.getFollowUsersPosts(userId, sort, size);
    }


}
