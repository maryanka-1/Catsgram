package com.example.catsgram.model.dto;

import com.example.catsgram.model.User;
import com.fasterxml.jackson.annotation.JsonFormat;
import jakarta.persistence.Column;
import lombok.Builder;
import lombok.Data;

import java.time.LocalDate;

@Data
public class PostRequest {
    private String author;

    private String photoUrl;
    private String description;
}
