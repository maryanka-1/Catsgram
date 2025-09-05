package com.example.catsgram.dao;

import com.example.catsgram.model.User;
//import com.example.catsgram.service.JDBCConnection;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.support.rowset.SqlRowSet;
import org.springframework.stereotype.Component;

import java.util.Optional;

@Component
@RequiredArgsConstructor
@Slf4j
public class UserDaoImpl implements UserDao {

//    private final JDBCConnection ds;
    private final JdbcTemplate template;


    @Override
    public Optional<User> findUserById(String id) {
        String query = "select * from cat_user where id = ?";
        SqlRowSet sqlRowSet = template.queryForRowSet(query, id);
        if(sqlRowSet.next()){
            User user = User.builder()
                    .id(sqlRowSet.getString("id"))
                    .username(sqlRowSet.getString("username"))
                    .nickname(sqlRowSet.getString("nickname"))
                    .build();
            log.info("Найден пользователь {}", user.toString());
            return Optional.of(user);
        }
        return Optional.empty();
    }
}
//select * from cat_user where id = ?