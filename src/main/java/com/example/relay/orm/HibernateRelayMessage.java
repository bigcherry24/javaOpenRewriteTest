package com.example.relay.orm;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.Table;

@Entity
@Table(name = "relay_message")
public class HibernateRelayMessage {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(name = "sender_id", nullable = false, length = 64)
    private String senderId;

    @Column(name = "recipient_msisdn", nullable = false, length = 24)
    private String recipientMsisdn;

    @Column(name = "payload", nullable = false, length = 2000)
    private String payload;

    @Column(name = "status", nullable = false, length = 20)
    private String status;

    public Long getId() {
        return id;
    }

    public String getRecipientMsisdn() {
        return recipientMsisdn;
    }
}
