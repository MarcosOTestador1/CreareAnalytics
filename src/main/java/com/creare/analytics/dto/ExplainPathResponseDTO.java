package com.creare.analytics.dto;

import lombok.AllArgsConstructor;
import lombok.Data;

import java.util.List;

@Data
@AllArgsConstructor
public class ExplainPathResponseDTO {

    private List<String> path;

    private List<String> explanation;

}