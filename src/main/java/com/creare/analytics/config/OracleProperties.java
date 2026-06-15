package com.creare.analytics.config;

import lombok.Data;
import org.springframework.boot.context.properties.ConfigurationProperties;
import org.springframework.stereotype.Component;

@Data
@Component
@ConfigurationProperties(prefix = "oracle")
public class OracleProperties {

    private String url;

    private String username;

    private String password;

}