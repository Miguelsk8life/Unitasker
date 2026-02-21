package ru.itis.demo.services;
import okhttp3.*;
import org.springframework.stereotype.Service;
import java.io.IOException;
import java.util.Objects;

//no es necesario este servicio, solo pon el sendMessage en el TelegramResponseHandler
// y guarda el token en propiedades

@Service
public class TelegramApiService {
    private static final String BOT_TOKEN = "7915908663:AAFaUPaacQukWA7MU4nc-6OyU_hqJdHhHLc";
    private static final String TELEGRAM_API_URL = "https://api.telegram.org/bot" + BOT_TOKEN;

    public void sendMessage(String chatId, String text) throws IOException {
        OkHttpClient client = new OkHttpClient();

        RequestBody body = new FormBody.Builder()
                .add("chat_id", chatId)
                .add("text", text)
                .build();

        // Construye la petición POST
        Request request = new Request.Builder()
                .url(TELEGRAM_API_URL + "/sendMessage")
                .post(body)
                .build();

        // Ejecuta la petición
        try (Response response = client.newCall(request).execute()) {
            if (!response.isSuccessful()) {
                throw new IOException("Error sending message : " + Objects.requireNonNull(response.body()).string());
            }
            else{
                System.out.println("Message was sent: " + Objects.requireNonNull(response.body()).string());
            }
        }/*catch (IOException e) {
            System.out.println("Error with the response : " + e.getMessage());
        }*/
    }
}