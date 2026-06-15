package com.creare.analytics.config;

import javax.sql.DataSource;

import org.springframework.boot.jdbc.DataSourceBuilder;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

@Configuration
@ConditionalOnProperty(
        name = "oracle.enabled",
        havingValue = "true")
public class DataSourceConfig {

    @Bean
    public DataSource dataSource(
            OracleProperties oracleProperties) {

        if (oracleProperties.getUrl() == null
                || oracleProperties.getUrl().isBlank()) {

            return null;

        }

        return DataSourceBuilder.create()
                .url(oracleProperties.getUrl())
                .username(oracleProperties.getUsername())
                .password(oracleProperties.getPassword())
                .build();

    }

    @Bean
    public JdbcTemplate jdbcTemplate(
            DataSource dataSource) {

        if (dataSource == null) {

            return null;

        }

        return new JdbcTemplate(
                dataSource);

    }

}