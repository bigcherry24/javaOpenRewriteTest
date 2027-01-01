package com.example.relay.api;

import com.example.relay.domain.RelayMessage;
import com.example.relay.service.RelayService;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/relay")
public class RelayController {
    private final RelayService relayService;

    public RelayController(RelayService relayService) {
        this.relayService = relayService;
    }

    @PostMapping
    @ResponseStatus(HttpStatus.ACCEPTED)
    public RelayMessage enqueue(@Valid @RequestBody RelayRequest request) {
        return relayService.enqueue(request);
    }
}
