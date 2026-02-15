package com.example.catsgram.repository;

import com.example.catsgram.model.User;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;
import java.util.Optional;

@Repository
public interface UserRepository extends JpaRepository<User, String> {
    @Query("select u " +
            "from User u " +
            "where u.nickname = ?1")
    User findUserByNick(String nickname);

    @Query("select u " +
            "from User u "+
            "where u.email = ?1")
    User findUserByEmail(String email);

    void addAll(List<User> batch);
}
