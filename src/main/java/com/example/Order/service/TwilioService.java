package com.example.Order.service;

import com.twilio.Twilio;
import com.twilio.rest.api.v2010.account.Message;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

@Service
public class TwilioService {

    @Value("${twilio.accountSid}")
    private String accountSid;

    @Value("${twilio.authToken}")
    private String authToken;

    @Value("${twilio.phoneNumber}")
    private String fromNumber;

    @Value("${twilio.whatsappNumber}")
    private String whatsapp;


    // Initialize Twilio
    private void initTwilio() {
        Twilio.init(accountSid, authToken);
    }

    // Send SMS
    public void sendSms(String to, String body) {
        initTwilio();
        Message.creator(
                new com.twilio.type.PhoneNumber(to),   // to
                new com.twilio.type.PhoneNumber(fromNumber), // from
                body
        ).create();
    }

    // Send WhatsApp
    public void sendWhatsapp(String to, String body) {
        initTwilio();
        Message.creator(
                new com.twilio.type.PhoneNumber("whatsapp:"+ to),   // to
                new com.twilio.type.PhoneNumber(whatsapp), // from
                body
        ).create();
    }
}
