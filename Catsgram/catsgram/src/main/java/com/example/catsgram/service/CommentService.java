package com.example.catsgram.service;


import com.example.catsgram.model.Comment;
import com.example.catsgram.model.CommentId;
import com.example.catsgram.model.dto.CommentResponse;
import com.example.catsgram.repository.CommentRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class CommentService {
    private final CommentRepository commentRepository;
    private final PostService postService;
    private final UserService userService;

    public CommentResponse add(Long postId, String userId, String text) {
        Comment newComment = Comment.builder()
                .id(CommentId.builder()
                        .postId(postId)
                        .serviceNumber(commentRepository.findNextServiceNumber(postId))
                        .build())
                .post(postService.findPostById(postId))
                .author(userService.findUserById(userId))
                .text(text)
                .build();
        Comment comment = commentRepository.save(newComment);
        return mapToCommentResponse(comment);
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

    public List<CommentResponse> getPageComments(Long postId, int size, int page) {
        Sort sort = Sort.by(Sort.Order.asc("id.serviceNumber"));
        Pageable pageable = PageRequest.of(page, size, sort);

        List<Comment> byIdPostId = commentRepository.findById_PostId(postId, pageable).getContent();
        List<CommentResponse> result = new ArrayList<>();
        byIdPostId.stream()
                .forEach(comment -> {
                    result.add(mapToCommentResponse(comment));
                });
        return result;

    }

    private CommentResponse mapToCommentResponse(Comment comment) {
        return CommentResponse.builder()
                .creationDate(comment.getCreationDate())
                .id(CommentResponse.CommentIdDTO.builder()
                        .postId(comment.getId() != null ? comment.getId().getPostId() : null)
                        .serviceNumber(comment.getId() != null ? comment.getId().getServiceNumber() : null)
                        .build())
                .author(CommentResponse.UserDTO.builder()
                        .id(comment.getAuthor() != null ? comment.getAuthor().getId() : null)
                        .nickname(comment.getAuthor() != null ? comment.getAuthor().getNickname() : null)
                        .build())
                .post(CommentResponse.PostDTO.builder()
                        .id(comment.getPost() != null ? comment.getPost().getId() : null)
                        .description(comment.getPost() != null ? comment.getPost().getDescription() : null)
                        .build())
                .textComment(comment.getText())
                .build();
    }
}
