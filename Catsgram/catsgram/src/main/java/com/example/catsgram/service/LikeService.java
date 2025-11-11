package com.example.catsgram.service;

import com.example.catsgram.model.Like;
import com.example.catsgram.repository.LikeRepository;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.stereotype.Service;

import java.util.concurrent.atomic.AtomicBoolean;

@Slf4j
@Service
@RequiredArgsConstructor
public class LikeService {
    private final LikeRepository likeRepository;
    private final PostService postService;
    private final UserService userService;


    public Like add(String userId, Long postId) {
        if (userId == null || postId == null) {
            throw new IllegalArgumentException("Не верные данные запроса");
        }
        Like like = Like.builder()
                .user(userService.findUserById(userId))
                .post(postService.findPostById(postId))
                .build();

        return likeRepository.save(like);
    }

    public boolean deleteLike(String userId, Long postId) {
        try {
            AtomicBoolean isLikeDeleted = new AtomicBoolean(false);
            likeRepository.findByUserIdAndPostId(userId, postId).ifPresent(like -> {
                likeRepository.deleteById(like.getId());
                isLikeDeleted.set(true);
            });
            return isLikeDeleted.get();
        } catch (Exception e) {
            log.error(e.getMessage());
            return false;
        }
    }

    public Page<Like> getPageLikes(Long postId, int size, int page) {
        Sort sort = Sort.by(Sort.Order.asc("post.id"));
        Pageable pageable = PageRequest.of(page, size, sort);
        return likeRepository.findByPost_Id(postId, pageable);
    }

    public int getCountLikes(Long postId) {
        return likeRepository.countByPost_Id(postId);
    }
}
