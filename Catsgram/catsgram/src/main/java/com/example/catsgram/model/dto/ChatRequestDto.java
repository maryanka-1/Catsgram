package com.example.catsgram.model.dto;

import lombok.Getter;
import lombok.ToString;

@ToString
@Getter
public class ChatRequestDto {
    private String userFrom;
    private String userTo;
    private String message;
}
