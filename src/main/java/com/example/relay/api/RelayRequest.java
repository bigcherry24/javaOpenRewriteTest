package com.example.relay.api;

import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.Size;

public class RelayRequest {
    @NotBlank
    @Size(max = 64)
    private String senderId;

    @NotBlank
    @Size(max = 24)
    private String recipientMsisdn;

    @NotBlank
    @Size(max = 2000)
    private String payload;

    public String getSenderId() {
        return senderId;
    }

    public void setSenderId(String senderId) {
        this.senderId = senderId;
    }

    public String getRecipientMsisdn() {
        return recipientMsisdn;
    }

    public void setRecipientMsisdn(String recipientMsisdn) {
        this.recipientMsisdn = recipientMsisdn;
    }

    public String getPayload() {
        return payload;
    }

    public void setPayload(String payload) {
        this.payload = payload;
    }
}
