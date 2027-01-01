package com.example.relay.codec;

import jakarta.xml.bind.DatatypeConverter;

public class LegacyPayloadCodec {
    public String encode(byte[] payload) {
        return DatatypeConverter.printBase64Binary(payload);
    }

    public byte[] decode(String encoded) {
        return DatatypeConverter.parseBase64Binary(encoded);
    }
}
