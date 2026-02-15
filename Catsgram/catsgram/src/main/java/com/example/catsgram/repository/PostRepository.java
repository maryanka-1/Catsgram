package com.example.catsgram.repository;

import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;
import org.springframework.stereotype.Repository;

import java.util.Collection;
import java.util.List;


@Repository
public interface PostRepository extends JpaRepository<Post, Long>, JpaSpecificationExecutor<Post> {
    List<Post> findByAuthor(User author);
    Page<Post> findByAuthorEmailIn(Collection<String> emails, Pageable page);

    void addAll(List<Post> batch);
}
