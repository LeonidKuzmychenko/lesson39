package lk.tech.dao;

import lk.tech.mapper.SubscriptionMapper;
import lk.tech.model.Subscription;
import lombok.RequiredArgsConstructor;
import org.springframework.jdbc.core.JdbcOperations;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
@RequiredArgsConstructor
public class SubscriptionDao {

    private final JdbcOperations jdbcTemplate;
    private final SubscriptionMapper subscriptionMapper;

    public Subscription addSubscription(Subscription subscription) {
        String sql = "insert into subscriptions (chat_id, name, image_url, price) values (?, ?, ?, ?) returning *";
        return jdbcTemplate.queryForObject(
                sql,
                subscriptionMapper,
                subscription.getChatId(),
                subscription.getName(),
                subscription.getImageUrl(),
                subscription.getPrice()
        );
    }

    public boolean removeSubscription(Long id, Long chatId) {
        String sql = "delete from subscriptions where chat_id = ? and id = ?";
        int updateRows = jdbcTemplate.update(sql, chatId, id);
        return updateRows > 0;
    }

    public List<Subscription> findAllSubscriptions(Long chatId) {
        String sql = "select * from subscriptions where chat_id = ?";
        return jdbcTemplate.query(sql, subscriptionMapper, chatId);
    }
}
