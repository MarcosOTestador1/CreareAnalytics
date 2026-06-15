package com.creare.analytics.interpreter;

import com.creare.analytics.integration.oracle.OracleQueryResponseDTO;
import org.springframework.stereotype.Service;

@Service
public class CauseAnalysisService {

    public String identifyCause(
            OracleQueryResponseDTO response) {

        if (response == null ||
                response.getRows() == null ||
                response.getRows().isEmpty()) {

            return "Nenhum registro encontrado";

        }

        return "Causa ainda não implementada";

    }

}