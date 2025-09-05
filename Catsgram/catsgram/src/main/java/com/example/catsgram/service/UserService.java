package com.example.catsgram.service;

import com.example.catsgram.dao.UserDao;
import com.example.catsgram.exceptions.InvalidEmailException;
import com.example.catsgram.exceptions.InvalidNickException;
import com.example.catsgram.exceptions.UserAlreadyExistException;
import com.example.catsgram.exceptions.UserNotFoundException;
import com.example.catsgram.model.User;
import com.example.catsgram.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;
import java.util.Optional;

@Service
@RequiredArgsConstructor
public class UserService {
    private final UserRepository repository;
    private final UserDao userDao;

    public List<User> getListUsers() {
        return repository.findAll();
    }

    @Transactional
    public void addUser(User user) {

        if (user.getEmail().isEmpty()) {
            throw new InvalidEmailException("Адрес электронной почты не может быть пустым.");
        }

        if (user.getNickname().isEmpty()) {
            throw new InvalidNickException("Ник не может быть пустым.");
        }

        if (repository.findUserByNick(user.getNickname()) != null) {
            throw new UserAlreadyExistException("Ник занят.");
        }

        if (user.getBirthday() == null) {
            throw new InvalidEmailException("Дата рождения должна быть заполнена.");
        }
        repository.save(user);
//        throw new RuntimeException();
    }


    public User findUserByEmail(String email) {
        User byEmail = repository.findUserByEmail(email);
        if (byEmail != null) {
            return byEmail;
        }
        throw new UserNotFoundException("Пользователь с " + email + " не найден");
    }

    public User findUserByNick(String nick) {
        return repository.findUserByNick(nick);
    }

    public User findUserById(String id) {
//        return repository.findById(id).orElseThrow(()-> new UserNotFoundException("User not found"));
        return  repository.findById(id).orElse(null);
    }
}
