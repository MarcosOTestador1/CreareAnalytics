package com.creare.analytics.schema;

import com.creare.analytics.integration.oracle.OracleQueryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@Service
public class SchemaBuilderService {

    public DatabaseSchemaDTO build(
            OracleQueryResponseDTO response) {

        Map<String, List<ColumnMetadataDTO>> columnsByTable =
                new HashMap<>();

        for (Map<String, Object> row : response.getRows()) {

            String tableName =
                    row.get("TABLE_NAME").toString();

            String columnName =
                    row.get("COLUMN_NAME").toString();

            String dataType =
                    row.get("DATA_TYPE").toString();

            columnsByTable.putIfAbsent(
                    tableName,
                    new ArrayList<>());

            columnsByTable.get(
                    tableName)
                    .add(
                            new ColumnMetadataDTO(
                                    columnName,
                                    dataType));

        }

        List<TableSchemaDTO> tables =
                new ArrayList<>();

        for (Map.Entry<String,
                List<ColumnMetadataDTO>> entry
                : columnsByTable.entrySet()) {

            tables.add(
                    new TableSchemaDTO(
                            entry.getKey(),
                            entry.getValue()));

        }

        return new DatabaseSchemaDTO(
                tables,
                new ArrayList<>());

    }

}