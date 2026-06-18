package com.creare.analytics.controller;

import com.creare.analytics.service.JoinDiscoveryService;
import com.creare.analytics.service.SchemaCacheService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.RestController;

import com.creare.analytics.schema.TableRelationshipDTO;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestParam;

import com.creare.analytics.dto.SqlJoinResponseDTO;
import com.creare.analytics.dto.JoinPathResponseDTO;

import java.util.List;
import com.creare.analytics.dto.SqlPathResponseDTO;

import com.creare.analytics.dto.ExplainPathResponseDTO;
import com.creare.analytics.dto.DiagramResponseDTO;

@RestController
@RequiredArgsConstructor
public class JoinController {

    private final JoinDiscoveryService joinDiscoveryService;

    private final SchemaCacheService schemaCacheService;

    @GetMapping("/join")
    public TableRelationshipDTO join(
            @RequestParam String source,
            @RequestParam String target) {

        return joinDiscoveryService.findJoin(
                source,
                target,
                schemaCacheService
                        .getSchema()
                        .getRelationships());

    }

    @GetMapping("/join/sql")
    public SqlJoinResponseDTO sql(
            @RequestParam String source,
            @RequestParam String target) {

        return joinDiscoveryService.buildSql(
                joinDiscoveryService.findJoin(
                        source,
                        target,
                        schemaCacheService
                                .getSchema()
                                .getRelationships()));

    }

    @GetMapping("/join/path")
public JoinPathResponseDTO path(
        @RequestParam String source,
        @RequestParam String target) {

    return joinDiscoveryService.findPath(
            source,
            target,
            schemaCacheService
                    .getSchema()
                    .getRelationships());

}

@GetMapping("/join/sql/path")
public SqlPathResponseDTO sqlPath(
        @RequestParam String source,
        @RequestParam String target) {

    return joinDiscoveryService.buildSqlPath(
            source,
            target,
            schemaCacheService
                    .getSchema()
                    .getRelationships());

}

   @GetMapping("/relationships")
public List<TableRelationshipDTO> relationships() {

    return schemaCacheService
            .getSchema()
            .getRelationships();

}

@GetMapping("/join/explain")
public ExplainPathResponseDTO explainPath(

        @RequestParam String source,

        @RequestParam String target) {

    return joinDiscoveryService.explainPath(
            source,
            target,
            schemaCacheService
                    .getSchema()
                    .getRelationships());

}

@GetMapping("/join/diagram")
public DiagramResponseDTO generateDiagram(

        @RequestParam String source,

        @RequestParam String target) {

    return joinDiscoveryService.generateDiagram(
            source,
            target,
            schemaCacheService
                    .getSchema()
                    .getRelationships());

}

}