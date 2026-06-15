package com.creare.analytics.schema;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class RelationshipMetadataDTO {

    private String parentTable;

    private String childTable;

    private String constraintName;

}