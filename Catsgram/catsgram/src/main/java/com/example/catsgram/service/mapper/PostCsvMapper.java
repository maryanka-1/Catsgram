package com.example.catsgram.service.mapper;

import com.example.catsgram.model.Post;
import com.example.catsgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDate;

@RequiredArgsConstructor
@Service
public class PostCsvMapper implements CsvMapper<Post>{
    private final UserService userService;

    @Override
    public Post map(String value) {
        String[] values = value.split(",");
        return Post.builder()
                .author(userService.findUserById(values[0]))
                .description(values[1])
                .photoUrl(values[2])
                .creationDate(LocalDate.parse(values[3]))
                .build();
    }
}
