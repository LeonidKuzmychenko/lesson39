package lk.tech.handler.command;

import lk.tech.dao.SubscriptionDao;
import lk.tech.handler.command.parent.Command;
import lk.tech.model.Subscription;
import lk.tech.model.User;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.stream.Collectors;

@Service
public class ShowCommand extends Command {

    private final SubscriptionDao subscriptionDao;

    public ShowCommand(TelegramClient telegramClient, SubscriptionDao subscriptionDao) {
        super(telegramClient);
        this.subscriptionDao = subscriptionDao;
    }

    public void command(String text, User user) {

        String subList = subscriptionDao.findAllSubscriptions(user.getChatId())
                .stream().map(Subscription::toString)
                .collect(Collectors.joining("\n"));
        String message = "Усі відслідковуванні товари: \n" + subList;

        sendMessage(message, user.getChatId());
    }
}
