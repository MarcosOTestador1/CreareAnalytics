package com.creare.analytics.integration.oracle;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

//@Service
@RequiredArgsConstructor
@ConditionalOnProperty(
        name = "oracle.enabled",
        havingValue = "true")
public class MetadataQueryService {

    private final OracleQueryExecutor oracleQueryExecutor;

    public OracleQueryResponseDTO loadColumns(
            String owner) {

        String sql =
                """
                SELECT
                    TABLE_NAME,
                    COLUMN_NAME,
                    DATA_TYPE
                FROM ALL_TAB_COLUMNS
                WHERE OWNER = '%s'
                ORDER BY TABLE_NAME, COLUMN_ID
                """.formatted(owner);

        return oracleQueryExecutor.execute(
                new OracleQueryRequestDTO(sql));

    }

    public OracleQueryResponseDTO loadRelationships(
            String owner) {

        String sql =
                """
                SELECT
                    ac.CONSTRAINT_NAME,
                    acc.TABLE_NAME,
                    acc.COLUMN_NAME
                FROM ALL_CONSTRAINTS ac
                JOIN ALL_CONS_COLUMNS acc
                    ON ac.CONSTRAINT_NAME = acc.CONSTRAINT_NAME
                WHERE ac.OWNER = '%s'
                AND ac.CONSTRAINT_TYPE = 'R'
                """.formatted(owner);

        return oracleQueryExecutor.execute(
                new OracleQueryRequestDTO(sql));

    }

}