package com.example.catsgram.dao;

import com.example.catsgram.model.Follow;
import com.example.catsgram.model.Post;
import com.example.catsgram.model.User;
import lombok.Getter;
import lombok.RequiredArgsConstructor;
import lombok.Setter;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Component
@RequiredArgsConstructor
public class FollowDaoImpl implements FollowDao {

    private final JdbcTemplate template;
    private final PostDao postDao;
    private final UserDao userDao;

    @Override
    public List<Post> getFollowFeed(String userId, int max) {
        String query = "select * from cat_follow where follower_id = ?";
        List<Follow> follows = template.query(query, (rs, row) -> getFollow(rs), userId);
        Set<User> authors = follows.stream()
                .map(follow -> follow.getAuthor())
                .map(author -> userDao.findUserById(author))
                .filter(user -> user.isPresent())
                .map(user -> user.get())
                .collect(Collectors.toSet());
        if (authors.isEmpty()) {
            return List.of();
        }
        return authors.stream()
                .map(author -> postDao.findPostsByUser(author))
                .flatMap(author -> author.stream())
                .sorted(Comparator.comparing(Post::getCreationDate).reversed())
                .limit(max)
                .toList();
    }

    private Follow getFollow(ResultSet rs) throws SQLException {
        return Follow.builder()
                .follower(rs.getString("follower_id"))
                .author(rs.getString("author_id"))
                .build();
    }

    @Override
    public boolean subscribe(String author, String follower) {
        if (userDao.findUserById(author).isPresent() &&
                userDao.findUserById(follower).isPresent()) {
            String query = "insert into cat_follow (author_id, follower_id) values (?, ?)";
            return template.update(query, author, follower)>0;
        } else return false;
    }
}
// select * from cat_follow where follower_id = ?
//insert into cat_follow (author_id, follower_id) values (?, ?);