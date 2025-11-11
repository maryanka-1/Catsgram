package com.example.catsgram.model.dto;

import lombok.Data;

import java.util.List;

@Data
public class ProfileDTO {
    private String userId;
    private String username;
    private String nickname;
    private List<PostDTO> posts;
}
