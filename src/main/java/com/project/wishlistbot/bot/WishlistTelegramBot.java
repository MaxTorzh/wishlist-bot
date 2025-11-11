package com.project.wishlistbot.bot;

import com.project.wishlistbot.config.TelegramBotConfig;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Component;
import org.telegram.telegrambots.bots.TelegramLongPollingBot;
import org.telegram.telegrambots.meta.api.methods.send.SendMessage;
import org.telegram.telegrambots.meta.api.objects.Update;
import org.telegram.telegrambots.meta.exceptions.TelegramApiException;

@Slf4j
@Component
public class WishlistTelegramBot extends TelegramLongPollingBot {

    private final TelegramBotConfig botConfig;

    public WishlistTelegramBot(TelegramBotConfig botConfig) {
        super(botConfig.getToken());
        this.botConfig = botConfig;
        log.info("🤖 Bot initialized with username: {}", botConfig.getUsername());
    }

    @Override
    public void onUpdateReceived(Update update) {
        log.info("📥 Received update: {}", update.getUpdateId());

        if (update.hasMessage() && update.getMessage().hasText()) {
            String messageText = update.getMessage().getText();
            Long chatId = update.getMessage().getChatId();
            String userFirstName = update.getMessage().getFrom().getFirstName();

            log.info("💬 Message from {} (chat {}): {}", userFirstName, chatId, messageText);

            if (messageText.equals("/start")) {
                sendMessage(chatId,
                        "🎉 Привет! Я бот для управления вишлистами!\n\nИспользуйте /help для списка команд.");
            } else if (messageText.equals("/help")) {
                sendMessage(chatId,
                        "📖 Доступные команды:\n/start - начать работу\n/help - помощь");
            } else {
                sendMessage(chatId,
                        "❌ Неизвестная команда. Используйте /help для списка команд.");
            }
        }
    }

    @Override
    public String getBotUsername() {
        return botConfig.getUsername();
    }

    private void sendMessage(Long chatId, String text) {
        try {
            SendMessage message = new SendMessage();
            message.setChatId(chatId.toString());
            message.setText(text);

            execute(message);
            log.info("✅ Sent message to chat {}: {}", chatId, text.replace("\n", " "));

        } catch (TelegramApiException e) {
            log.error("❌ Error sending message to chat {}: {}", chatId, e.getMessage());
        }
    }
}