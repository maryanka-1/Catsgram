package com.example.catsgram.dao;

import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import lombok.Data;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.List;

@Component
@RequiredArgsConstructor
@Slf4j
public class PostDaoImpl implements PostDao{
    private final JdbcTemplate template;

    @Override
    public Collection<Post> findPostsByUser(User owner) {
    String request = "select * from cat_post where author_id = ? order by creation_date desc";
        return template.query(request, (rs, row)-> makePost(owner, rs), owner.getId());

    }

    private Post makePost(User owner, ResultSet resultSet) throws SQLException {
        String description = resultSet.getString("description");
        String photoUrl = resultSet.getString("photo_url");
        LocalDate creationDate = resultSet.getDate("creation_date").toLocalDate();
        return Post.builder()
                .author(owner)
                .description(description)
                .photoUrl(photoUrl)
                .creationDate(creationDate)
                .build();
    }
}

