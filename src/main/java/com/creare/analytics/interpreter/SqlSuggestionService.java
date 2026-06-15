package com.creare.analytics.interpreter;

import com.creare.analytics.integration.ai.OpenAIService;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class SqlSuggestionService {

    private final OpenAIService openAIService;

    public String suggestSql(
            String problemDescription) {

        return openAIService.generateSql(
                problemDescription);

    }

}