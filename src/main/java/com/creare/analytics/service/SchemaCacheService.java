package com.creare.analytics.service;

import com.creare.analytics.schema.DatabaseSchemaDTO;
import lombok.Getter;
import org.springframework.stereotype.Service;

@Service
@Getter
public class SchemaCacheService {

    private DatabaseSchemaDTO schema;

    public void updateSchema(
            DatabaseSchemaDTO schema) {

        this.schema = schema;

    }

    public boolean isLoaded() {

        return schema != null;

    }

}