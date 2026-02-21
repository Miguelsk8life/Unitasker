package ru.itis.demo.services;
import com.fasterxml.jackson.databind.ObjectMapper;
import lombok.Data;
import lombok.extern.slf4j.Slf4j;
import okhttp3.OkHttpClient;
import okhttp3.Request;
import okhttp3.Response;
import org.springframework.stereotype.Service;
import ru.itis.demo.dto.TelegramUpdate;

import java.io.IOException;
import java.util.List;
import java.util.Objects;

@Slf4j
@Service
public class TelegramPollingService {
    private final OkHttpClient client;
    private final ObjectMapper mapper;
    private final TelegramResponseHandler responseHandler;
    private long lastUpdateId = 0;

    public TelegramPollingService(OkHttpClient client, ObjectMapper mapper, TelegramResponseHandler responseHandler) {
        this.client = client;
        this.mapper = mapper;
        this.responseHandler = responseHandler;
    }

    public void pollUpdates() throws IOException {
        String token = "7915908663:AAFaUPaacQukWA7MU4nc-6OyU_hqJdHhHLc";
        String TELEGRAM_API_URL = "https://api.telegram.org/bot" + token;
        String url = TELEGRAM_API_URL + "/getUpdates?offset=" + (lastUpdateId + 1) + "&timeout=5" ;
        Request request = new Request.Builder().url(url).build();
        try(Response response = client.newCall(request).execute()) {
        if(!response.isSuccessful()) {
            throw new IOException("Error : " + response.code());
        }
        String jsonResponse = Objects.requireNonNull(response.body()).string();
        processUpdates(jsonResponse);
        }
    }

    private void processUpdates(String jsonResponse) throws IOException {
        TelegramUpdateResponse updateResponse = mapper.readValue(jsonResponse, TelegramUpdateResponse.class);
        if(updateResponse.getResult() != null) {
            for(TelegramUpdate update : updateResponse.getResult()){
               System.out.println("updateId: " + update.getUpdateId());
                //lastUpdateId = Math.max(lastUpdateId , update.getUpdateId());
                lastUpdateId = update.getUpdateId();
                responseHandler.HandleUpdate(update);
            }
        }
    }

    @Data
    private static class TelegramUpdateResponse {
        private boolean ok;
        private List<TelegramUpdate> result;
    }

}