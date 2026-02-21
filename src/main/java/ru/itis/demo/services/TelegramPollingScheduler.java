package ru.itis.demo.services;
import org.springframework.scheduling.annotation.Scheduled;
import org.springframework.stereotype.Component;
import java.io.IOException;

@Component
public class TelegramPollingScheduler {
    private final TelegramPollingService pollingService;

    public TelegramPollingScheduler(TelegramPollingService pollingService) {
        this.pollingService = pollingService;
    }

    @Scheduled(fixedDelay = 5000)
    public void runPolling() {
        try {
            pollingService.pollUpdates();
        } catch (IOException e) {
            System.err.println("Error en polling: " + e.getMessage());
        }
    }
}
