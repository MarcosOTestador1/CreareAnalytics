package com.creare.analytics.service;

import com.creare.analytics.schema.TableSchemaDTO;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SchemaSearchService {

    private final SchemaCacheService schemaCacheService;

    public TableSchemaDTO findTable(
            String tableName) {

        if (schemaCacheService.getSchema() == null) {

            return null;

        }

        return schemaCacheService
                .getSchema()
                .getTables()
                .stream()
                .filter(table ->
                        table.getTableName()
                                .equalsIgnoreCase(tableName))
                .findFirst()
                .orElse(null);

    }

}