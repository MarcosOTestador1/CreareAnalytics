package com.creare.analytics.controller;

import com.creare.analytics.interpreter.AnalysisRequestDTO;
import com.creare.analytics.interpreter.AnalysisResponseDTO;
import com.creare.analytics.interpreter.InterpreterService;
import lombok.RequiredArgsConstructor;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/interpreter")
@RequiredArgsConstructor
public class InterpreterController {

    private final InterpreterService interpreterService;

    @PostMapping
    public AnalysisResponseDTO interpret(
            @RequestBody AnalysisRequestDTO request) {

        return interpreterService.interpret(request);

    }

}