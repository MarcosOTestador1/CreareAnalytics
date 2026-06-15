package com.creare.analytics.integration.oracle;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

//@Service
@RequiredArgsConstructor
public class OracleConnectionService {

    private final OracleQueryExecutor oracleQueryExecutor;

    public boolean isConnected() {

        try {

            OracleQueryRequestDTO request =
                    new OracleQueryRequestDTO(
                            "SELECT SYSDATE FROM DUAL");

            oracleQueryExecutor.execute(request);

            return true;

        } catch (Exception ex) {

            return false;

        }

    }

}