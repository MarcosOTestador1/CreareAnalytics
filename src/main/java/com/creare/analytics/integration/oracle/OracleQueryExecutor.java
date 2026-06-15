package com.creare.analytics.integration.oracle;

import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

//@Service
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