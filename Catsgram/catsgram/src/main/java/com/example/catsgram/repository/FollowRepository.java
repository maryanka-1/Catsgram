package com.example.catsgram.repository;

import com.example.catsgram.model.Follow;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;


public interface FollowRepository extends JpaRepository<Follow, String> {
    Optional<Follow> findByAuthorIdAndFollowerId(String authorId, String followerId);
}
