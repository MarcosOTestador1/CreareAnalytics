package com.creare.analytics.schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TableSchemaDTO {

    private String tableName;

    private List<ColumnMetadataDTO> columns;

}