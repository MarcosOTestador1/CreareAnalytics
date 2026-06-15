package com.creare.analytics.service;

import com.creare.analytics.schema.ColumnMetadataDTO;
import com.creare.analytics.schema.TableSchemaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class ColumnSearchService {

    private final SchemaSearchService schemaSearchService;

    public ColumnMetadataDTO findColumn(
            String tableName,
            String columnName) {

        TableSchemaDTO table =
                schemaSearchService.findTable(
                        tableName);

        if (table == null) {

            return null;

        }

        return table.getColumns()
                .stream()
                .filter(column ->
                        column.getColumnName()
                                .equalsIgnoreCase(columnName))
                .findFirst()
                .orElse(null);

    }

}