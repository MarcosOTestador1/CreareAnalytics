package com.creare.analytics.interpreter;

import lombok.AllArgsConstructor;
import lombok.Data;
import lombok.NoArgsConstructor;

@Data
@AllArgsConstructor
@NoArgsConstructor
public class AnalysisResponseDTO {

    private String problem;

    private String possibleCause;

    private String suggestedSolution;

    private String sqlSuggestion;

}