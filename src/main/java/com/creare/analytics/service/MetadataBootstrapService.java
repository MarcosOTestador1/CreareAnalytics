package com.creare.analytics.service;

import com.creare.analytics.integration.oracle.MetadataQueryService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;
import com.creare.analytics.schema.SchemaBuilderService;
import com.creare.analytics.integration.oracle.OracleQueryResponseDTO;
import com.creare.analytics.schema.DatabaseSchemaDTO;
import com.creare.analytics.schema.RelationshipBuilderService;
import com.creare.analytics.schema.TableRelationshipDTO;

import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(
        name = "oracle.enabled",
        havingValue = "true")
public class MetadataBootstrapService {

    private final SchemaCacheService schemaCacheService;

    private final RelationshipBuilderService relationshipBuilderService;

    private final MetadataQueryService metadataQueryService;
    
    private final SchemaBuilderService schemaBuilderService;
    @PostConstruct
public void loadMetadata() {

    log.info(
            "Iniciando carregamento do catálogo Oracle");

    OracleQueryResponseDTO columnsResponse =
        metadataQueryService.loadColumns(
                "AERO");

DatabaseSchemaDTO schema =
        schemaBuilderService.build(
                columnsResponse);

OracleQueryResponseDTO relationshipsResponse =
        metadataQueryService.loadRelationships(
                "AERO");

List<TableRelationshipDTO> relationships =
        relationshipBuilderService.build(
                relationshipsResponse);

schema.setRelationships(
        relationships);

schemaCacheService.updateSchema(
        schema);

    log.info(
            "Catálogo Oracle carregado com sucesso");

}

}