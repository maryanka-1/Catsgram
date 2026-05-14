package com.example.catsgram.controller;

import com.example.catsgram.model.User;
import com.example.catsgram.service.CsvExecutorService;
import com.example.catsgram.service.UserService;
import com.example.catsgram.service.mapper.UserCsvMapper;
import com.example.catsgram.service.saver.UserEntitySaver;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.web.bind.annotation.*;

import java.io.IOException;
import java.util.*;


@RestController
@Slf4j
@RequiredArgsConstructor
@RequestMapping("/users")
public class UserController {

    private final UserService service;
    private final CsvExecutorService<User> csvExecutorService;

    @GetMapping("/execute")
    public int execute() throws InterruptedException, IOException {
        log.debug("количество пользователей до добавления: {}", service.getListUsers().size());
        csvExecutorService.execute(new UserCsvMapper(), new UserEntitySaver(service), "users.csv", new User());

        return service.getListUsers().size();
    }

    @GetMapping
    public Collection<User> getUsers() throws IOException {

        List<User> listUsers = service.getListUsers();
        log.debug("количество пользователей на данный момент = {}", listUsers.size());
        return listUsers;
    }

    @PostMapping
    public User createUser(@RequestBody User newUser) {
        service.add(newUser);
        log.info("Пользователь {} был создан", newUser.toString());
        return newUser;
    }

    @PutMapping
    public User updateUser(@RequestBody User newUser) {
        service.add(newUser);
        log.info("Пользователь {} был обновлен", newUser.toString());
        return newUser;
    }

    @GetMapping("/user/{email}")
    public User getUserByEmail(@PathVariable("email") String email){
        User result = service.findUserByEmail(email);
        log.info("Пользователь с email: {} - {}", email, result.toString());
        return result;
    }

    @GetMapping("/{login}")
    public User getUserById(@PathVariable("login") String login){
        return service.findUserById(login);
    }

    @GetMapping("/nick/{nickname}")
    public User findUserByNick(@PathVariable("nickname") String nickname){
        return service.findUserByNick(nickname);
    }
}
