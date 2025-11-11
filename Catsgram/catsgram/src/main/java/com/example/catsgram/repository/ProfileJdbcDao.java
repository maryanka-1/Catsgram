package com.example.catsgram.repository;

import com.example.catsgram.model.dto.ProfileWithPostsAndCounts;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.simple.JdbcClient;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class ProfileJdbcDao {
    private final JdbcClient client;

    public List<ProfileWithPostsAndCounts> findProfile(String userId){
        return client.sql("""
                select u.id as user_id,
                	u.username as user_username,
                	u.nickname as user_nickname,
                	p.id as post_id,
                	p.creation_date as post_creation_date,
                	p.photo_url as post_photo_url,
                	COALESCE((select count(*) from cat_comment cc WHERE cc.post_id = p.id), 0) as comments_count,
                	COALESCE((SELECT COUNT(*) FROM cat_like cl where cl.post_id = cl.id), 0) as likes_count
                from (
                	select id, nickname, username
                	FROM cat_user
                	WHERE id=:userId) as u
                left JOIN cat_post p on p.author_id = u.id
                ORDER by p.creation_date DESC
                """)
                .param("userId", userId)
                .query(ProfileWithPostsAndCounts.class)
                .list();
    }

}
