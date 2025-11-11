package com.example.catsgram.service;

import com.example.catsgram.model.Like;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import com.example.catsgram.repository.LikeRepository;
import org.junit.jupiter.api.BeforeEach;
import org.junit.jupiter.api.Test;
import org.junit.jupiter.api.extension.ExtendWith;
import org.mockito.InjectMocks;
import org.mockito.Mock;
import org.mockito.junit.jupiter.MockitoExtension;
import org.springframework.data.domain.*;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

import static org.assertj.core.api.Assertions.assertThat;
import static org.junit.jupiter.api.Assertions.*;
import static org.mockito.ArgumentMatchers.any;
import static org.mockito.Mockito.*;

@ExtendWith(MockitoExtension.class)
class LikeServiceTest {
    @InjectMocks
    private LikeService likeService;

    private User user;
    private Post post;

    @Mock
    private LikeRepository likeRepository;

    @Mock
    private PostService postService;

    @Mock
    private UserService userService;

    @BeforeEach
    void init(){
        user = new User();
        user.setId("tom");
        user.setUsername("Tommy");
        user.setNickname("_tommy_");
        user.setEmail("tom@mail.ru");
        user.setBirthday(LocalDate.now());
        post = new Post();
        post.setId(1L);
        post.setAuthor(user);
        post.setCreationDate(LocalDate.now());
        post.setPhotoUrl("url");
        post.setDescription("first post");
    }

    @Test
    void shouldCreateLike_thenValid() {
        when(userService.findUserById("tom")).thenReturn(user);
        when(postService.findPostById(1L)).thenReturn(post);
        Like expected = Like.builder().post(post).user(user).build();
        when(likeRepository.save(any(Like.class))).thenReturn(expected);
        Like result = likeService.add("tom", 1L);
        assertThat(result).isNotNull();
        assertThat(result).isEqualTo(expected);
        assertThat(result.getUser()).isEqualTo(user);
        assertThat(result.getPost()).isEqualTo(post);
        verify(userService).findUserById("tom");
    }

    @Test
    void shouldCreateLike_thenInvalid(){
        assertThrows(IllegalArgumentException.class, ()-> likeService.add(null, null));
    }

    @Test
    void shouldDeleteLike_getTrue() {
        Like like = Like.builder().post(post).user(user).build();
        when(likeRepository.findByUserIdAndPostId("tom", 1L)).thenReturn(Optional.ofNullable(like));
        boolean result = likeService.deleteLike("tom", 1L);
        assertThat(result).isTrue();
        verify(likeRepository).findByUserIdAndPostId("tom", 1L);
        verify(likeRepository).deleteById(like.getId());
    }

    @Test
    void shouldDeleteLike_getTrueWithoutCallDeleteById() {
        when(likeRepository.findByUserIdAndPostId("tom", 1L)).thenReturn(Optional.empty());
        boolean result = likeService.deleteLike("tom", 1L);
        assertThat(result).isFalse();
        verify(likeRepository).findByUserIdAndPostId("tom", 1L);
        verify(likeRepository, never()).deleteById(anyLong());
    }

//    @Test
//    void shouldDeleteLike_getFalse(){
//        when(likeRepository.findByUserIdAndPostId("tom", 1L)).thenThrow(new RuntimeException());
//        boolean result = likeService.deleteLike("tom", 1L);
//        assertThat(result).isFalse();
//        verify(likeRepository).findByUserIdAndPostId("tom", 1L);
//        verify(likeRepository, never()).deleteById(anyLong());
//    }

    @Test
    void getPageLikes() {
        Like like = Like.builder().post(post).user(user).build();
        List<Like> listLikes = List.of(like);
        Sort sort = Sort.by(Sort.Order.asc("post.id"));
        Pageable pageable = PageRequest.of(0,5, sort);
        Page<Like> expected = new PageImpl<>(listLikes);
        when(likeRepository.findByPost_Id(1L, pageable)).thenReturn(new PageImpl<>(listLikes));
        Page<Like> actual = likeService.getPageLikes(1L, 5, 0);

        assertThat(actual).isEqualTo(expected);
        verify(likeRepository).findByPost_Id(1L, pageable);

    }

    @Test
    void getCountLikes() {
        when(likeRepository.countByPost_Id(anyLong())).thenReturn(1);
        int expected = 1;
        int actual = likeService.getCountLikes(1L);
        assertThat(actual).isEqualTo(expected);
        verify(likeRepository).countByPost_Id(1L);

    }
}