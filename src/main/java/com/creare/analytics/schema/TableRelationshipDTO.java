package com.creare.analytics.schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class TableRelationshipDTO {

    private String sourceTable;

    private String sourceColumn;

    private String targetTable;

    private String targetColumn;

}