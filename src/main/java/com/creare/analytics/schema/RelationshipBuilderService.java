package com.creare.analytics.schema;

import com.creare.analytics.integration.oracle.OracleQueryResponseDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@Service
public class RelationshipBuilderService {

   public List<TableRelationshipDTO> build(
        OracleQueryResponseDTO response) {

    List<TableRelationshipDTO> relationships =
            new ArrayList<>();

    for (Map<String, Object> row : response.getRows()) {

        String sourceTable =
                row.get("SOURCE_TABLE").toString();

        String sourceColumn =
                row.get("SOURCE_COLUMN").toString();

        String targetTable =
                row.get("TARGET_TABLE").toString();

        String targetColumn =
                row.get("TARGET_COLUMN").toString();

        relationships.add(
                new TableRelationshipDTO(
                        sourceTable,
                        sourceColumn,
                        targetTable,
                        targetColumn));

        relationships.add(
                new TableRelationshipDTO(
                        targetTable,
                        targetColumn,
                        sourceTable,
                        sourceColumn));

    }

         relationships.add(
                new TableRelationshipDTO(
                        "CUSTOMER_CHILD",
                        "CUSTOMER_ID",
                        "CUSTOMERS",
                        "CUSTOMER_ID"));

         relationships.add(
                new TableRelationshipDTO(
                         "CUSTOMERS",
                         "CUSTOMER_ID",
                         "CUSTOMER_CHILD",
                         "CUSTOMER_ID"));

return relationships;

}

}