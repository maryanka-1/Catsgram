package com.example.catsgram.repository;

import com.example.catsgram.model.Comment;
import com.example.catsgram.model.CommentId;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;

public interface CommentRepository extends JpaRepository<Comment, CommentId> {

    @Query("select coalesce(max(c.id.serviceNumber), 0)+1 from Comment c where c.id.postId = ?1")
    long findNextServiceNumber(Long postId);

    Page<Comment> findById_PostId(Long postId, Pageable pageable);

}
