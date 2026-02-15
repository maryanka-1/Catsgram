package com.example.catsgram.service.saver;

import com.example.catsgram.model.Post;
import com.example.catsgram.repository.PostRepository;
import com.example.catsgram.service.PostService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@RequiredArgsConstructor
@Service
public class PostEntitySaver implements EntitySaver<Post> {
    private final PostService postService;

    @Override
    public void add(Post entity) {
        postService.addPostFromCsv(entity);
    }

    @Override
    public void saveBatch(List<Post> batch) {
        postService.addAll(batch);
    }

}
