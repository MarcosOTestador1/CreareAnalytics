package com.creare.analytics.service;

import com.creare.analytics.dto.HealthResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class HealthService {

    public HealthResponseDTO getHealth() {

        return new HealthResponseDTO(
                "UP",
                "Creare Analytics",
                "1.0.0"
        );

    }

}