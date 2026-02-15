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
                .id(Long.valueOf(values[0]))
                .author(userService.findUserById(values[1]))
                .description(values[2])
                .photoUrl(values[3])
                .creationDate(LocalDate.parse(values[4]))
                .build();
    }
}
