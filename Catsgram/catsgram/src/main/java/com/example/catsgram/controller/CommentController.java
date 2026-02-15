package com.example.catsgram.controller;

import com.example.catsgram.model.Comment;
import com.example.catsgram.model.CommentId;
import com.example.catsgram.model.dto.CommentRequest;
import com.example.catsgram.model.dto.CommentResponse;
import com.example.catsgram.service.CommentService;
import lombok.RequiredArgsConstructor;

import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/comments")
@RequiredArgsConstructor
public class CommentController {
    private final CommentService commentService;

    @PostMapping
    public CommentResponse addComment(@RequestBody CommentRequest commentRequest) {
        return commentService.add(commentRequest.postId(),
                commentRequest.userId(),
                commentRequest.text());
    }

    @DeleteMapping
    public boolean deleteComment(@RequestBody CommentId commentId) {
        return commentService.deleteComment(
                commentId.getPostId(),
                commentId.getServiceNumber());
    }

    @GetMapping("/{postId}")
    public List<CommentResponse> getListComments(@PathVariable Long postId,
                                                 @RequestParam(defaultValue = "5") int size,
                                                 @RequestParam(defaultValue = "0") int page){
        return commentService.getPageComments(postId, size, page);
    }


}
