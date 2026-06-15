package com.creare.analytics.service;

import com.creare.analytics.dto.HealthResponseDTO;
import com.creare.analytics.integration.oracle.OracleConnectionService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class HealthService {

    private final OracleConnectionService oracleConnectionService;

    public HealthResponseDTO getHealth() {

        return new HealthResponseDTO(
                "UP",
                "Creare Analytics",
                "1.0.0",
                oracleConnectionService.isConnected()
        );

    }

}