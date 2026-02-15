package com.example.catsgram.service.saver;

import com.example.catsgram.model.User;
import com.example.catsgram.service.UserService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;


@RequiredArgsConstructor
@Service
public class UserEntitySaver implements EntitySaver<User> {
    private final UserService service;

    @Override
    public void add(User entity) {
        service.add(entity);
    }

    @Override
    public void saveBatch(List<User> batch) {
        service.addAll(batch);
    }
}
