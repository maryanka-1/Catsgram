package com.example.catsgram.model.dto;

public record CommentRequest(
        String userId,
        Long postId,
        String text
) {}
