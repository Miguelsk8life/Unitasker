package ru.itis.demo.dto;
import com.fasterxml.jackson.annotation.JsonProperty;
import lombok.Data;

@Data
public class TelegramUpdate {
    @JsonProperty("update_id")
    private long updateId;

    @JsonProperty("message")
    private TelegramMessage message;

    @Data
    public static class TelegramMessage {
        @JsonProperty("message_id")
        private long messageId;

        @JsonProperty("chat")
        private Chat chat;

        @JsonProperty("text")
        private String text;

    }

    @Data
    public static class Chat{
        @JsonProperty("id")
        private long id;

        @JsonProperty("first_name")
        private String firstName;
    }
}
