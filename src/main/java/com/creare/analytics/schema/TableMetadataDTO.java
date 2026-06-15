package com.creare.analytics.schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TableMetadataDTO {

    private String tableName;

    private String columnName;

    private String dataType;

}