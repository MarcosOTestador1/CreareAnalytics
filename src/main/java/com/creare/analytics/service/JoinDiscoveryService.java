package com.creare.analytics.service;

import com.creare.analytics.dto.SqlJoinResponseDTO;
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

    public SqlJoinResponseDTO buildSql(
            TableRelationshipDTO relationship) {

        if (relationship == null) {

            return new SqlJoinResponseDTO(
                    "Relacionamento não encontrado");

        }

        String sourceAlias =
                relationship
                        .getSourceTable()
                        .substring(
                                0,
                                1);

        String targetAlias =
                relationship
                        .getTargetTable()
                        .substring(
                                0,
                                1);

        String sql =
                """
                SELECT *
                FROM %s %s
                JOIN %s %s
                    ON %s.%s = %s.%s
                """
                .formatted(
                        relationship.getSourceTable(),
                        sourceAlias,
                        relationship.getTargetTable(),
                        targetAlias,
                        sourceAlias,
                        relationship.getSourceColumn(),
                        targetAlias,
                        relationship.getTargetColumn());

        return new SqlJoinResponseDTO(
                sql);

    }

}