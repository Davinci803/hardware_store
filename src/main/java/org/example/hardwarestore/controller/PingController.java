package org.example.hardwarestore.controller;

import org.example.hardwarestore.dto.PingResponseDto;
import org.example.hardwarestore.service.PingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
public class PingController {

    private final PingService pingService;

    public PingController(PingService pingService) {
        this.pingService = pingService;
    }

    @GetMapping("/ping")
    public PingResponseDto ping() {
        return new PingResponseDto(pingService.getStatus());
    }
}
