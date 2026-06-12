package lk.tech.handler.command;

import lk.tech.handler.command.parent.Command;
import lk.tech.model.User;
import org.springframework.stereotype.Service;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Service
public class DefaultCommand extends Command {

    public DefaultCommand(TelegramClient telegramClient) {
        super(telegramClient);
    }

    public void command(String text, User user) {
        String message = """
                        Я не знаю такої команди.
                        Ти можешь управляти мною за допомогою команд:
                        /add - додати відслідковування ціни товару
                        /remove - видалити відслідковування ціни товару
                        /show - відобразити усі мої відслідковування
                        """;
        sendMessage(message, user.getChatId());
    }
}
