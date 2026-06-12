package lk.tech.handler.command.parent;

import lk.tech.model.User;
import lombok.RequiredArgsConstructor;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@RequiredArgsConstructor
public abstract class Command {

    private final TelegramClient telegramClient;

    public abstract void command(String message, User user);

    public void sendMessage(String message, Long charId) {
        SendMessage sendMessage = SendMessage.builder()
                .chatId(charId)
                .text(message)
                .build();

        try {
            telegramClient.execute(sendMessage);
        } catch (TelegramApiException e) {
            System.out.println("RozetkaBot send message failed");
        }
    }
}
