package com.example.relay.web;

import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;
import org.springframework.util.concurrent.ListenableFuture;
import org.springframework.web.client.AsyncRestTemplate;

@Component
public class LegacyAsyncGateway {
    private final AsyncRestTemplate restTemplate = new AsyncRestTemplate();

    public ListenableFuture<ResponseEntity<String>> checkProvider(String providerUrl) {
        return restTemplate.getForEntity(providerUrl, String.class);
    }
}
