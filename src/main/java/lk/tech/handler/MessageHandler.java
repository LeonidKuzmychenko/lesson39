package lk.tech.handler;

import lk.tech.cache.RozetkaCache;
import lk.tech.handler.command.*;
import lk.tech.model.User;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class MessageHandler {

    private final RozetkaCache rozetkaCache;

    private final StartCommand startCommand;
    private final AddCommand addCommand;
    private final RemoveCommand removeCommand;
    private final ShowCommand showCommand;
    private final DefaultCommand defaultCommand;
    private final WaitProductAction waitProductAction;

    public void handle(String message, User user){
        if (message.startsWith("/")){
            switch (message) {
                case "/start" -> startCommand.command(message, user);
                case "/add" -> addCommand.command(message, user);
                case "/remove" -> removeCommand.command(message, user);
                case "/show" -> showCommand.command(message, user);
                default -> defaultCommand.command(message, user);
            }
            return;
        }

        String action = rozetkaCache.getActions().get(user.getChatId());
        switch (action) {
            case "wait_product" -> waitProductAction.command(message, user);
        }
    }
}
