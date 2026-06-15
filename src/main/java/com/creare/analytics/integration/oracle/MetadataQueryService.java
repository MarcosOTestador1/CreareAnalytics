package com.creare.analytics.integration.oracle;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

@Service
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
                a.TABLE_NAME SOURCE_TABLE,
                c.COLUMN_NAME SOURCE_COLUMN,
                b.TABLE_NAME TARGET_TABLE,
                d.COLUMN_NAME TARGET_COLUMN
            FROM ALL_CONSTRAINTS a
            JOIN ALL_CONSTRAINTS b
                ON a.R_CONSTRAINT_NAME = b.CONSTRAINT_NAME
            JOIN ALL_CONS_COLUMNS c
                ON a.CONSTRAINT_NAME = c.CONSTRAINT_NAME
            JOIN ALL_CONS_COLUMNS d
                ON b.CONSTRAINT_NAME = d.CONSTRAINT_NAME
            WHERE a.CONSTRAINT_TYPE = 'R'
            AND a.OWNER = '%s'
            ORDER BY
                a.TABLE_NAME,
                c.COLUMN_NAME
            """.formatted(owner);

    return oracleQueryExecutor.execute(
            new OracleQueryRequestDTO(sql));

}

}