package lk.tech.handler.command;

import lk.tech.cache.RozetkaCache;
import lk.tech.dao.SubscriptionDao;
import lk.tech.dto.ProductInfoDto;
import lk.tech.handler.command.parent.Command;
import lk.tech.model.Subscription;
import lk.tech.model.User;
import lk.tech.web.RozetkaWebClient;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Service
public class WaitProductAction extends Command {

    private final RozetkaCache rozetkaCache;
    private final RozetkaWebClient rozetkaWebClient;
    private final SubscriptionDao subscriptionDao;

    public WaitProductAction(TelegramClient telegramClient, RozetkaCache rozetkaCache, RozetkaWebClient rozetkaWebClient, SubscriptionDao subscriptionDao) {
        super(telegramClient);
        this.rozetkaCache = rozetkaCache;
        this.rozetkaWebClient = rozetkaWebClient;
        this.subscriptionDao = subscriptionDao;
    }

    public void command(String url,User user) {
        rozetkaCache.getActions().remove(user.getChatId());

        ProductInfoDto productInfo = rozetkaWebClient.getData(url);
        Subscription subscription = new Subscription();
        subscription.setChatId(user.getChatId());
        subscription.setName(productInfo.getName());
        subscription.setImageUrl(productInfo.getImage());
        subscription.setPrice(productInfo.getPrice());

        subscriptionDao.addSubscription(subscription);
        String message = "Слідкую за товаром: " + productInfo.getName();
        sendMessage(message, user.getChatId());
    }
}
