package com.example.catsgram.service.mapper;

import com.example.catsgram.model.User;
import com.example.catsgram.model.UserState;
import lombok.extern.slf4j.Slf4j;

import java.time.LocalDate;

import static com.example.catsgram.model.UserState.*;

@Slf4j
public class UserCsvMapper implements CsvMapper<User>{
    @Override
    public User map(String value) {
        String[] values = value.split(",");
        return User.builder()
                .nickname(values[0])
                .id(values[1])
                .birthday(LocalDate.parse(values[2]))
                .email(values[3])
                .username(values[4])
                .state(checkState(values[5]))
                .build();
    }

    private UserState checkState(String state) {
        return switch (state) {
            case "ACTIVE" -> ACTIVE;
            case "BLOCKED" -> BLOCKED;
            case "DELETED" -> DELETED;
            default -> {
                log.error("Не корректный тип статуса: {}", state);
                throw new IllegalStateException("Unexpected value: " + state);
            }
        };
    }
}

