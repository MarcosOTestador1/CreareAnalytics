package com.creare.analytics.interpreter;

import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class InterpreterService {

    private final SqlSuggestionService sqlSuggestionService;

    private final AnalysisEngineService analysisEngineService;

    public AnalysisResponseDTO interpret(
            AnalysisRequestDTO request) {

        String sql =
                sqlSuggestionService.suggestSql(
                        request.getProblemDescription());

        DiagnosisResultDTO diagnosis =
                analysisEngineService.analyze(
                        "Consulta Oracle temporariamente desativada");

        return new AnalysisResponseDTO(
                request.getProblemDescription(),
                diagnosis.getPossibleCause(),
                diagnosis.getSuggestedSolution(),
                sql);

    }

}