package com.example.catsgram.repository;

import com.example.catsgram.model.Feed;
import com.example.catsgram.model.Follow;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface FollowRepository extends JpaRepository<Follow, Long> {
}
