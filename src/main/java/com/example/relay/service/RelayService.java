package com.example.relay.service;

import com.example.relay.api.RelayRequest;
import com.example.relay.domain.RelayMessage;
import com.example.relay.persistence.RelayMessageMapper;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.sql.Timestamp;

@Service
public class RelayService {
    private final RelayMessageMapper messageMapper;

    public RelayService(RelayMessageMapper messageMapper) {
        this.messageMapper = messageMapper;
    }

    @Transactional
    public RelayMessage enqueue(RelayRequest request) {
        RelayMessage message = new RelayMessage();
        message.setSenderId(request.getSenderId());
        message.setRecipientMsisdn(request.getRecipientMsisdn());
        message.setPayload(request.getPayload());
        message.setStatus("QUEUED");
        message.setCreatedAt(new Timestamp(System.currentTimeMillis()));
        messageMapper.insert(message);
        return message;
    }
}
