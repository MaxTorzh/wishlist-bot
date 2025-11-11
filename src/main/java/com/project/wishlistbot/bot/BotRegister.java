package com.project.wishlistbot.bot;

import lombok.extern.slf4j.Slf4j;
import org.springframework.context.event.ContextRefreshedEvent;
import org.springframework.context.event.EventListener;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.meta.TelegramBotsApi;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;
import org.telegram.telegrambots.updatesreceivers.DefaultBotSession;

@Slf4j
@Component
public class BotRegister {

    private final WishlistTelegramBot bot;

    public BotRegister(WishlistTelegramBot bot) {
        this.bot = bot;
    }

    @EventListener({ContextRefreshedEvent.class})
    public void init() {
        try {
            TelegramBotsApi telegramBotsApi = new TelegramBotsApi(DefaultBotSession.class);
            telegramBotsApi.registerBot(bot);
            log.info("✅ Telegram bot successfully registered with username: {}", bot.getBotUsername());
        } catch (TelegramApiException e) {
            log.error("❌ Failed to register bot: {}", e.getMessage());
            throw new RuntimeException("Bot registration failed", e);
        }
    }
}
