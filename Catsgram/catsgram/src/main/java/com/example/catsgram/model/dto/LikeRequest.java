package com.example.catsgram.model.dto;

public record LikeRequest(
        String userId,
        Long postId
) {}
