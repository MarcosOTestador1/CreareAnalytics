package com.creare.analytics.service;

import com.creare.analytics.dto.JoinNodeDTO;
import com.creare.analytics.dto.JoinPathResponseDTO;
import com.creare.analytics.dto.SqlJoinResponseDTO;
import com.creare.analytics.dto.SqlPathResponseDTO;
import com.creare.analytics.schema.TableRelationshipDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;
import java.util.Set;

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
                                        .equalsIgnoreCase(sourceTable)
                                        &&
                                        relationship
                                                .getTargetTable()
                                                .equalsIgnoreCase(targetTable))
                .findFirst()
                .orElse(null);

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

    public JoinPathResponseDTO findPath(
            String sourceTable,
            String targetTable,
            List<TableRelationshipDTO> relationships) {

        Queue<JoinNodeDTO> queue =
                createQueue();

        Set<String> visited =
                createVisitedSet();

        queue.add(
                new JoinNodeDTO(
                        sourceTable,
                        null));

        visited.add(
                sourceTable);

        while (!queue.isEmpty()) {

            JoinNodeDTO currentNode =
                    queue.poll();

            if (currentNode
                    .getTableName()
                    .equalsIgnoreCase(
                            targetTable)) {

                List<String> path =
                        buildTablePath(
                                currentNode);

                System.out.println(
                        path);

                return new JoinPathResponseDTO(
                        path);

            }

            for (TableRelationshipDTO relationship : relationships) {

                if (relationship
                        .getSourceTable()
                        .equalsIgnoreCase(
                                currentNode.getTableName())) {

                    String nextTable =
                            relationship
                                    .getTargetTable();

                    if (!visited.contains(
                            nextTable)) {

                        visited.add(
                                nextTable);

                        queue.add(
                                new JoinNodeDTO(
                                        nextTable,
                                        currentNode));

                    }

                }

            }

        }

        return new JoinPathResponseDTO(
                new ArrayList<>());

    }

    public SqlPathResponseDTO buildSqlPath(
            String sourceTable,
            String targetTable,
            List<TableRelationshipDTO> relationships) {

        JoinPathResponseDTO path =
                findPath(
                        sourceTable,
                        targetTable,
                        relationships);

        List<String> tables =
                path.getPath();

        System.out.println(
                tables);

        List<TableRelationshipDTO> joinRelationships =
                new ArrayList<>();

        for (int i = 0; i < tables.size() - 1; i++) {

            String currentTable =
                    tables.get(i);

            String nextTable =
                    tables.get(i + 1);

            TableRelationshipDTO relationship =
                    findJoin(
                            currentTable,
                            nextTable,
                            relationships);

            joinRelationships.add(
                    relationship);

            System.out.println(
                    relationship);

        }

        StringBuilder sql =
                new StringBuilder();

        sql.append(
                "SELECT *\n");

        TableRelationshipDTO firstRelationship =
                joinRelationships.get(
                        0);

        sql.append(
                "FROM ")
                .append(
                        firstRelationship.getSourceTable())
                .append(
                        "\n");

        for (TableRelationshipDTO relationship : joinRelationships) {

            sql.append(
                    "JOIN ")
                    .append(
                            relationship.getTargetTable())
                    .append(
                            "\n");

            sql.append(
                    "    ON ")
                    .append(
                            relationship.getSourceTable())
                    .append(
                            ".")
                    .append(
                            relationship.getSourceColumn())
                    .append(
                            " = ")
                    .append(
                            relationship.getTargetTable())
                    .append(
                            ".")
                    .append(
                            relationship.getTargetColumn())
                    .append(
                            "\n");

        }

        return new SqlPathResponseDTO(
                sql.toString());

    }

    private Set<String> createVisitedSet() {

        return new HashSet<>();

    }

    private Queue<JoinNodeDTO> createQueue() {

        return new LinkedList<>();

    }

    private List<String> buildTablePath(
            JoinNodeDTO node) {

        List<String> path =
                new ArrayList<>();

        while (node != null) {

            path.add(
                    node.getTableName());

            node =
                    node.getParent();

        }

        Collections.reverse(
                path);

        return path;

    }

}
