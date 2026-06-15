package com.creare.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class HealthResponseDTO {

    private String status;
    private String application;
    private String version;
    private boolean oracleConnected;

}