package lk.tech.bot;

import lk.tech.cache.RozetkaCache;
import lk.tech.dao.SubscriptionDao;
import lk.tech.dao.UserDao;
import lk.tech.handler.MessageHandler;
import lk.tech.model.Subscription;
import lk.tech.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.longpolling.util.LongPollingSingleThreadUpdateConsumer;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.api.objects.message.Message;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

import java.util.stream.Collectors;

@Service
@RequiredArgsConstructor
public class RozetkaBot implements LongPollingSingleThreadUpdateConsumer {

    private final UserDao userDao;
    private final MessageHandler messageHandler;

    @Override
    public void consume(Update update) {
        Message message = update.getMessage();
        Long chatId = message.getChatId();
        String text = message.getText();

        User currentUser = userDao.findUserByChatId(chatId).orElseGet(() -> userDao.addUser(chatId));

        messageHandler.handle(text, currentUser);
    }
}
