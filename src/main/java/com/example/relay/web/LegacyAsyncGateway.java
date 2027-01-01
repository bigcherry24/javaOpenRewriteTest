package com.example.relay.web;

import org.springframework.http.HttpHeaders;
import org.springframework.http.ResponseEntity;
import org.springframework.stereotype.Component;

import java.net.URI;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.util.concurrent.CompletableFuture;

@Component
public class LegacyAsyncGateway {
    private final HttpClient httpClient = HttpClient.newHttpClient();

    public CompletableFuture<ResponseEntity<String>> checkProvider(String providerUrl) {
        HttpRequest request = HttpRequest.newBuilder(URI.create(providerUrl)).GET().build();
        return httpClient.sendAsync(request, HttpResponse.BodyHandlers.ofString())
                .thenApply(response -> {
                    HttpHeaders headers = new HttpHeaders();
                    response.headers().map().forEach(headers::put);
                    return ResponseEntity.status(response.statusCode())
                            .headers(headers)
                            .body(response.body());
                });
    }
}
