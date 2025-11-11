package com.example.catsgram.controller;


import com.example.catsgram.model.Like;
import com.example.catsgram.model.dto.LikeRequest;
import com.example.catsgram.service.LikeService;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/likes")
public class LikeController {
    private final LikeService likeService;

    @PostMapping
    public Like addLike(@RequestBody LikeRequest like) {
        return likeService.add(like.userId(), like.postId());
    }
//@PostMapping
//public Like addLike(@RequestBody Like like) {
//    return likeService.add(like);
//}

    @DeleteMapping
    public boolean deleteLike(@RequestParam String userId,
                              @RequestParam Long postId) {
        return likeService.deleteLike(userId, postId);
    }

    @GetMapping("/{postId}")
    public Page<Like> getListLikes(@PathVariable Long postId,
                                   @RequestParam(defaultValue = "5") int size,
                                   @RequestParam(defaultValue = "0") int page) {
        return likeService.getPageLikes(postId, size, page);
    }

    @GetMapping("/count")
    public int getCountLikes(@RequestParam Long postId){
        return likeService.getCountLikes(postId);
    }

}
