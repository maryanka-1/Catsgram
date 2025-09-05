package com.example.catsgram.dao;

import com.example.catsgram.model.Message;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.jdbc.core.simple.SimpleJdbcInsert;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;
import java.time.LocalDate;
import java.util.Collection;
import java.util.Map;

@Component
public class ChatDaoImpl implements ChatDao {
    private final JdbcTemplate jdbcTemplate;
    private final SimpleJdbcInsert insert;

    public ChatDaoImpl(JdbcTemplate jdbcTemplate) {
        this.jdbcTemplate = jdbcTemplate;
        this.insert = new SimpleJdbcInsert(jdbcTemplate).withTableName("cat_chat").usingGeneratedKeyColumns("id");
    }

    @Override
    public void saveMessage(Message message) {
        if (message.getId() != null) {
            String sql = """
                    update cat_chat set user_from=?,
                                        user_to=?,
                                        send_date=?,
                                        message=?,
                                        user_read=?
                    where id=?;
                    """;
            jdbcTemplate.update(sql, message.getUserFrom(),
                    message.getUserTo(),
                    message.getData(),
                    message.getMessage(),
                    message.isUserRead(),
                    message.getId());
        } else {
            insert.execute(Map.of("user_from", message.getUserFrom(),
                    "user_to", message.getUserTo(),
                    "send_date", LocalDate.now(),
                    "message", message.getMessage(),
                    "user_read", false));
        }
    }

    @Override
    public Collection<Message> getChat(String userFrom, String userTo) {
        String sql = "select * from cat_chat where (user_from = ? and user_to = ?) or (user_from = ? and user_to = ?)";
        return jdbcTemplate.query(sql, (rs, row) -> makeChat(rs), userFrom, userTo, userTo, userFrom);
    }

    private Message makeChat(ResultSet resultSet) throws SQLException {
//        Long id = (long)resultSet.getInt("id");
//        String userFrom = resultSet.getString("user_from");
//        String userTo = resultSet.getString("user_to");
//        LocalDate date = resultSet.getDate("send_date").toLocalDate();
//        String message = resultSet.getString("message");
//        boolean userRead = resultSet.getBoolean("user_read");
//        return Message.builder()
//                .id(id)
//                .userFrom(userFrom)
//                .userTo(userTo)
//                .data(date)
//                .message(message)
//                .userRead(userRead)
//                .build();
        return null;
    }

    public int markAsRead(Integer idMessage) {
        String sql = """
                update cat_chat set user_read=true
                where id=?;
                """;
        return jdbcTemplate.update(sql, idMessage);
    }
}
//update cat_chat set user_from=?, user_to=?, send_date=?, message=?, user_read=? where id=?;
//insert into cat_chat (user_from, user_to, send_date, message, user_read) values (?, ?, ?, ?, ?);