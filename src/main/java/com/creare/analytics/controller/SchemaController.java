package com.creare.analytics.controller;

import com.creare.analytics.schema.TableSchemaDTO;
import com.creare.analytics.service.SchemaCacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.RestController;

import java.util.HashMap;
import java.util.Map;

import java.util.Optional;

import java.util.List;
import com.creare.analytics.schema.TableRelationshipDTO;

import java.util.stream.Collectors;
import java.util.List;

import org.springframework.web.bind.annotation.RequestParam;
import java.util.List;

import java.util.stream.Collectors;

@RestController
@RequiredArgsConstructor
public class SchemaController {

    private final SchemaCacheService schemaCacheService;

    @GetMapping("/schema")
    public Map<String, Object> schema() {

        Map<String, Object> response =
                new HashMap<>();

        response.put(
                "loaded",
                schemaCacheService.isLoaded());

        if (schemaCacheService.isLoaded()) {

            response.put(
                    "tables",
                    schemaCacheService
                            .getSchema()
                            .getTables()
                            .size());

            response.put(
                    "relationships",
                    schemaCacheService
                            .getSchema()
                            .getRelationships()
                            .size());

        }

        return response;

    }

    @GetMapping("/schema/{table}")
public TableSchemaDTO table(
        @PathVariable String table) {

    Optional<TableSchemaDTO> result =
            schemaCacheService
                    .getSchema()
                    .getTables()
                    .stream()
                    .filter(
                            t -> t.getTableName()
                                    .equalsIgnoreCase(
                                            table))
                    .findFirst();

    return result.orElse(
            null);

}

@GetMapping("/schema/{table}/relationships")
public List<TableRelationshipDTO> relationships(
        @PathVariable String table) {

    return schemaCacheService
            .getSchema()
            .getRelationships()
            .stream()
            .filter(
                    relationship ->
                            relationship
                                    .getSourceTable()
                                    .equalsIgnoreCase(
                                            table))
            .collect(
                    Collectors.toList());

}

@GetMapping("/schema/search")
public List<String> search(
        @RequestParam String name) {

    return schemaCacheService
            .getSchema()
            .getTables()
            .stream()
            .map(
                    TableSchemaDTO::getTableName)
            .filter(
                    tableName ->
                            tableName
                                    .contains(
                                            name.toUpperCase()))
            .collect(
                    Collectors.toList());

}

}