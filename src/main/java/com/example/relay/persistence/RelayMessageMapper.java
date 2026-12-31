package com.example.relay.persistence;

import com.example.relay.domain.RelayMessage;
import org.apache.ibatis.annotations.Param;

import java.util.List;

public interface RelayMessageMapper {
    int insert(RelayMessage message);

    RelayMessage findById(@Param("id") long id);

    List<RelayMessage> findByRecipient(@Param("recipientMsisdn") String recipientMsisdn);
}
