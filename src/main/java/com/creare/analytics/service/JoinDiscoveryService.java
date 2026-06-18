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
                buildAlias(
                        relationship
                                .getSourceTable());

        String targetAlias =
                buildAlias(
                        relationship
                                .getTargetTable());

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

        List<String> aliases =
                new ArrayList<>();

        for (String table : tables) {

            aliases.add(
                    buildAlias(
                            table));

        }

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
                "SELECT\n");

        for (int i = 0; i < aliases.size(); i++) {

            sql.append(
                    "    ")
                    .append(
                            aliases.get(
                                    i))
                    .append(
                            ".*");

            if (i < aliases.size() - 1) {

                sql.append(
                        ",");

            }

            sql.append(
                    "\n");

        }

        TableRelationshipDTO firstRelationship =
                joinRelationships.get(
                        0);

        String sourceAlias =
                buildAlias(
                        firstRelationship.getSourceTable());

        sql.append(
                "\nFROM ")
                .append(
                        firstRelationship.getSourceTable())
                .append(
                        " ")
                .append(
                        sourceAlias)
                .append(
                        "\n");

        for (TableRelationshipDTO relationship : joinRelationships) {

            String targetAlias =
                    buildAlias(
                            relationship.getTargetTable());

            sql.append(
                    "\nJOIN ")
                    .append(
                            relationship.getTargetTable())
                    .append(
                            " ")
                    .append(
                            targetAlias)
                    .append(
                            "\n");

            String currentAlias =
                    buildAlias(
                            relationship.getSourceTable());

            sql.append(
                    "    ON ")
                    .append(
                            currentAlias)
                    .append(
                            ".")
                    .append(
                            relationship.getSourceColumn())
                    .append(
                            " = ")
                    .append(
                            targetAlias)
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

    private String buildAlias(
            String tableName) {

        String[] words =
                tableName.split(
                        "_");

        StringBuilder alias =
                new StringBuilder();

        for (String word : words) {

            alias.append(
                    word.charAt(
                            0));

        }

        return alias.toString();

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