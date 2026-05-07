package org.example.hardwarestore.service;

import org.junit.jupiter.api.Test;

import static org.junit.jupiter.api.Assertions.assertEquals;

class PingServiceTest {

    @Test
    void shouldReturnOkStatus() {
        PingService pingService = new PingService();

        assertEquals("ok", pingService.getStatus());
    }
}
