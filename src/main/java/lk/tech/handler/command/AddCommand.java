package lk.tech.handler.command;

import lk.tech.cache.RozetkaCache;
import lk.tech.handler.command.parent.Command;
import lk.tech.model.User;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Service
public class AddCommand extends Command {

    private final RozetkaCache rozetkaCache;

    public AddCommand(TelegramClient telegramClient, RozetkaCache rozetkaCache) {
        super(telegramClient);
        this.rozetkaCache = rozetkaCache;
    }

    public void command(String text, User user){
        rozetkaCache.getActions().put(user.getChatId(), "wait_product");
        String message = "Відправ посилання на товар, якій хочешь відслідковувати";
        sendMessage(message, user.getChatId());
    }
}
