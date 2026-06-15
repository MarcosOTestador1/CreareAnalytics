package com.creare.analytics.integration.oracle;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

import java.util.List;
import java.util.Map;

@Service
@ConditionalOnProperty(
        name = "oracle.enabled",
        havingValue = "true")
public class OracleQueryExecutor {

    private final JdbcTemplate jdbcTemplate;

    public OracleQueryExecutor(
            JdbcTemplate jdbcTemplate) {

        this.jdbcTemplate = jdbcTemplate;
    }

    public OracleQueryResponseDTO execute(
            OracleQueryRequestDTO request) {

        List<Map<String, Object>> rows =
                jdbcTemplate.queryForList(
                        request.getSql());

        return new OracleQueryResponseDTO(rows);

    }

}