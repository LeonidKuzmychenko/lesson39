package lk.tech.config;

import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.telegram.telegrambots.client.okhttp.OkHttpTelegramClient;
import org.telegram.telegrambots.longpolling.TelegramBotsLongPollingApplication;
import org.telegram.telegrambots.meta.generics.TelegramClient;

@Configuration
public class BotConfig {

    @Bean
    public TelegramBotsLongPollingApplication telegramBotsLongPollingApplication(){
        return new TelegramBotsLongPollingApplication();
    }

    @Bean
    public TelegramClient telegramClient(){
        return new OkHttpTelegramClient("");
    }
}
