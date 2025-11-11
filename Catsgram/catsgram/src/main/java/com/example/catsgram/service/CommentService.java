package com.example.catsgram.service;


import com.example.catsgram.model.Comment;
import com.example.catsgram.model.CommentId;
import com.example.catsgram.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostService postService;
    private final UserService userService;

    public Comment add(Long postId, String userId, String text) {
        Comment newComment = Comment.builder()
                .id(CommentId.builder()
                        .postId(postId)
                        .serviceNumber(commentRepository.findNextServiceNumber(postId))
                        .build())
                .post(postService.findPostById(postId))
                .author(userService.findUserById(userId))
                .text(text)
                .build();
        return commentRepository.save(newComment);
    }

    public boolean deleteComment(Long postId, long serviceNumber) {
        try {
            commentRepository.findById(CommentId.builder()
                    .postId(postId)
                    .serviceNumber(serviceNumber)
                    .build()).ifPresentOrElse(comment -> {
                        commentRepository.deleteById(comment.getId());
                    }, () -> System.out.println("Comment with " + serviceNumber + " not found")
            );
            return true;
        } catch (Exception e) {
            log.error(e.getMessage());
            return false;
        }
    }

    public Page<Comment> getPageComments(Long postId, int size, int page) {
        Sort sort = Sort.by(Sort.Order.asc("id.serviceNumber"));
        Pageable pageable = PageRequest.of(page, size, sort);

        return commentRepository.findById_PostId(postId, pageable);
    }
}
