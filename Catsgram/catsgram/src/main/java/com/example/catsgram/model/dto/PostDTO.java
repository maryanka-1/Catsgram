package com.example.catsgram.model.dto;

import lombok.Data;

import java.time.LocalDate;

@Data
public class PostDTO {
    private Long postId;
    private LocalDate postCreationDate;
    private String postPhotoUrl;
    private int commentsCount;
    private int likesCount;
}
