package com.creare.analytics.interpreter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AnalysisEngineService {

    public DiagnosisResultDTO analyze(
            String sqlResult) {

        return new DiagnosisResultDTO(
                "Causa ainda não identificada",
                "Solução ainda não implementada");

    }

}