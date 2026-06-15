package com.creare.analytics.service;

import com.creare.analytics.integration.oracle.MetadataQueryService;
import jakarta.annotation.PostConstruct;
import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import org.springframework.boot.autoconfigure.condition.ConditionalOnProperty;

//@Service
@RequiredArgsConstructor
@Slf4j
@ConditionalOnProperty(
        name = "oracle.enabled",
        havingValue = "true")
public class MetadataBootstrapService {

    private final SchemaCacheService schemaCacheService;

    private final MetadataQueryService metadataQueryService;

    @PostConstruct
    public void loadMetadata() {

        log.info(
                "MetadataBootstrapService inicializado");

        log.info(
                "Carregamento do catálogo Oracle será implementado na V1.3.2");

    }

}