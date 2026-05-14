package com.example.catsgram.service;

import com.example.catsgram.exceptions.PostNotFoundException;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import com.example.catsgram.model.dto.PostRequest;
import com.example.catsgram.repository.FeedRepository;
import com.example.catsgram.repository.FollowRepository;
import com.example.catsgram.repository.PostRepository;
import jakarta.persistence.criteria.Predicate;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.domain.Sort;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Service
@RequiredArgsConstructor
public class PostService {

    private final PostRepository repository;
    private final UserService userService;
    private final FollowRepository followRepository;
    private final FeedRepository feedRepository;

    public Post createPost(PostRequest dto) {
        User author = userService.findUserById(dto.getAuthor());
        Post post = Post.builder()
                .creationDate(LocalDate.now())
                .description(dto.getDescription())
                .photoUrl(dto.getPhotoUrl())
                .author(author)
                .build();
        return repository.save(post);
    }

    public void addPostFromCsv(Post post) {
        if (post != null) {
            repository.save(post);
        }
    }

    public Post findPostById(Long id) {
        return repository.findById(id).orElseThrow(() -> new PostNotFoundException("Post not found"));
    }

    public List<Post> findAll(String typeSort, int size, int page) {
        Sort sort = Sort.by("creationDate");
        if ("desc".equalsIgnoreCase(typeSort)) {
            sort = sort.descending();
        } else {
            sort = sort.ascending();
        }
        Pageable pageable = PageRequest.of(page, size, sort);
        return repository.findAll(pageable).getContent();
    }

    public List<Post> searchPosts(String author, LocalDate date) {
        User user = userService.findUserById(author);
        Specification<Post> specification = (root, query, cb) -> {
            Predicate predicate = cb.conjunction();
            if (user != null) {
                predicate = cb.and(predicate, cb.equal(root.get("author"), user));
            } else if (!author.equals("all")) {
                System.out.println("Пользователь " + author + " не найден или был удален. Но вы можете увидить других котиков))");
            }
            if (!date.isEqual(LocalDate.of(1900, 1, 1))) {
                predicate = cb.and(predicate, cb.equal(root.get("creationDate"), date));
            }
            return predicate;
        };
        return repository.findAll(specification);
    }
//через follow +

    public Collection<Post> findPostsByUser(User owner) {
        Collection<Post> result = repository.findByAuthor(owner);
        if (!result.isEmpty()) {
            return result;
        } else throw new PostNotFoundException("Post not found");
    }

    public void addAll(List<Post> batch) {
        repository.saveAll(batch);
    }
}
