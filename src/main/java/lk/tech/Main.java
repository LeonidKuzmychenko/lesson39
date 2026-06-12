package lk.tech;

import lk.tech.bot.RozetkaBot;
import lk.tech.config.AppConfig;
import org.springframework.context.ApplicationContext;
import org.springframework.context.annotation.AnnotationConfigApplicationContext;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

public class Main {
    public static void main(String[] args) throws InterruptedException {
        ApplicationContext context = new AnnotationConfigApplicationContext(AppConfig.class);

        TelegramBotsLongPollingApplication app = context.getBean(TelegramBotsLongPollingApplication.class);
        RozetkaBot rozetkaBot = context.getBean(RozetkaBot.class);

        try {
            app.registerBot("", rozetkaBot);
        } catch (TelegramApiException e) {
            System.out.println("Register bot failed");
        }

        Thread.currentThread().join();
    }
}