package com.creare.analytics.schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.util.List;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class DatabaseSchemaDTO {

    private List<TableSchemaDTO> tables;

    private List<TableRelationshipDTO> relationships;

}