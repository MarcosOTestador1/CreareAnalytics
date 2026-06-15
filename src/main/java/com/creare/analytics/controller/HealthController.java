package com.creare.analytics.controller;

import com.creare.analytics.dto.ApiResponse;
import com.creare.analytics.dto.HealthResponseDTO;
import com.creare.analytics.service.HealthService;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
public class HealthController {

    private final HealthService healthService;

    public HealthController(HealthService healthService) {
        this.healthService = healthService;
    }

    @GetMapping("/health")
    public ApiResponse<HealthResponseDTO> health() {

        return new ApiResponse<>(
                true,
                "Operação realizada com sucesso",
                healthService.getHealth()
        );

    }

}