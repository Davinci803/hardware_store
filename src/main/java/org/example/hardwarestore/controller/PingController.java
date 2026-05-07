package org.example.hardwarestore.controller;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.example.hardwarestore.dto.PingResponseDto;
import org.example.hardwarestore.service.PingService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/v1/system")
@Tag(name = "System", description = "System utility endpoints")
public class PingController {

    private final PingService pingService;

    public PingController(PingService pingService) {
        this.pingService = pingService;
    }

    @GetMapping("/ping")
    @Operation(summary = "Ping service", description = "Health-check endpoint for quick API verification")
    @ApiResponses({
            @ApiResponse(responseCode = "200", description = "Service available")
    })
    public PingResponseDto ping() {
        return new PingResponseDto(pingService.getStatus());
    }
}
