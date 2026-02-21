package ru.itis.demo.services;


import lombok.extern.slf4j.Slf4j;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Component;
import org.springframework.web.client.RestTemplate;

@Slf4j
@Component
public class SmsServiceImpl implements SmsService {
    @Value("${sms.ru.login}")
    private String login;

    @Value("${sms.ru.password}")
    private String password;

    @Value("${sms.ru.url}")
    private String url;


    @Autowired
    private RestTemplate restTemplate;

    @Override
    public void sendSms(String phoneNumber, String message) {
       String url = this.url + "?login=" + login + "&psw=" + password + "&phones="
               + phoneNumber + "&mes=" + message;
       log.info(url);
       String answer = restTemplate.getForObject(url, String.class);
       log.info(answer);
        System.out.println(answer);
    }
}
