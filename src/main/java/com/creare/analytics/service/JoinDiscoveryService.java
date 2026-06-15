package com.creare.analytics.service;

import com.creare.analytics.schema.TableRelationshipDTO;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class JoinDiscoveryService {

    public TableRelationshipDTO findJoin(
        String sourceTable,
        String targetTable,
        List<TableRelationshipDTO> relationships) {

    return relationships
            .stream()
            .filter(
                    relationship ->
                            relationship
                                    .getSourceTable()
                                    .equalsIgnoreCase(
                                            sourceTable)
                            &&
                            relationship
                                    .getTargetTable()
                                    .equalsIgnoreCase(
                                            targetTable))
            .findFirst()
            .orElse(
                    null);

}

}