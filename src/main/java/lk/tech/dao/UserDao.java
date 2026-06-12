package lk.tech.dao;

import lk.tech.mapper.UserMapper;
import lk.tech.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.dao.EmptyResultDataAccessException;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
@RequiredArgsConstructor
public class UserDao {

    private final JdbcTemplate jdbcTemplate;
    private final UserMapper userMapper;

    public User addUser(long chatId) {
        return jdbcTemplate.queryForObject("insert into telegram_users(chat_id) values (?) returning *", userMapper, chatId);
    }

    public Optional<User> findUserByChatId(long chatId) {
        try {
            User user = jdbcTemplate.queryForObject("select * from telegram_users where chat_id = ?", userMapper, chatId);
            return Optional.of(user);
        } catch (EmptyResultDataAccessException e) {
            return Optional.empty();
        }
    }
}
