package com.example.catsgram.model.dto;


import com.example.catsgram.model.CommentId;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import com.example.catsgram.model.UserState;
import jakarta.persistence.*;
import lombok.Builder;
import lombok.Data;
import lombok.NonNull;

import java.time.LocalDate;

@Data
@Builder
public class CommentResponse {
    private CommentIdDTO id;
    private String text;
    private UserDTO author;
    private PostDTO post;
    private LocalDate creationDate;
    private String textComment;

    @Builder
    @Data
    public static class CommentIdDTO{
        @NonNull
        private Long postId;
        @NonNull
        private long serviceNumber;
    }

    @Builder
    @Data
    public static class UserDTO{
        private String id;
        private String nickname;
        private String username;
        private LocalDate birthday;
        private UserState state;
    }

    @Builder
    @Data
    public static class PostDTO{
        private Long id;
        private String author;
        private LocalDate creationDate;
        private String photoUrl;
        private String description;
    }
}
