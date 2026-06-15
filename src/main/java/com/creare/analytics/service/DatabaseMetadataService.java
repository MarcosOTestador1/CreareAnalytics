package com.creare.analytics.service;

import com.creare.analytics.schema.TableMetadataDTO;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;

@Service
public class DatabaseMetadataService {

    public List<TableMetadataDTO> loadMetadata() {

        return new ArrayList<>();

    }

}