package lk.tech.handler.command;

import lk.tech.handler.command.parent.Command;
import lk.tech.model.User;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Service
public class RemoveCommand extends Command {

    public RemoveCommand(TelegramClient telegramClient) {
        super(telegramClient);
    }

    public void command(String text, User user) {
        String message = "Обери товар для якого хочешь відмінити відслідковування";
        sendMessage(message, user.getChatId());
    }
}
