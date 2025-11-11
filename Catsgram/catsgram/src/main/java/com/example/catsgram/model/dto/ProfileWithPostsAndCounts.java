package com.example.catsgram.model.dto;

import lombok.Getter;
import org.springframework.data.relational.core.mapping.Column;

import java.time.LocalDate;

/*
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
	WHERE id='tom') as u
left JOIN cat_post p on p.author_id = u.id
ORDER by p.creation_date DESC
* */
@Getter
public class ProfileWithPostsAndCounts {
    @Column("user_id")
    private String userId;

    @Column("user_username")
    private String userUsername;

    @Column("user_nickname")
    private String userNickname;

    @Column("post_id")
    private Long postId;

    @Column("post_creation_date")
    private LocalDate postCreationDate;

    @Column("post_photo_url")
    private String postPhotoUrl;

    @Column("comments_count")
    private int commentsCount;

    @Column("likes_count")
    private int likesCount;

}
