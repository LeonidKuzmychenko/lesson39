package lk.tech.mapper;

import lk.tech.model.Subscription;
import lk.tech.model.User;
import org.springframework.jdbc.core.RowMapper;
import org.springframework.stereotype.Component;

import java.sql.ResultSet;
import java.sql.SQLException;

@Component
public class SubscriptionMapper implements RowMapper<Subscription> {

    @Override
    public Subscription mapRow(ResultSet rs, int rowNum) throws SQLException {
        Subscription subscription = new Subscription();
        subscription.setId(rs.getLong("id"));
        subscription.setChatId(rs.getLong("chat_id"));
        subscription.setName(rs.getString("name"));
        subscription.setImageUrl(rs.getString("image_url"));
        subscription.setPrice(rs.getLong("price"));
        return subscription;
    }

}
