package com.creare.analytics.service;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class RelationshipSearchService {

    private final SchemaCacheService schemaCacheService;

}