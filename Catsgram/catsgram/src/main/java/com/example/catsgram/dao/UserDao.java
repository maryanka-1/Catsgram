package com.example.catsgram.dao;

import com.example.catsgram.model.User;

import java.util.Collection;
import java.util.Optional;

public interface UserDao {
    Optional<User> findUserById(String id);
//    Collection<User> findAllUsers();

}
