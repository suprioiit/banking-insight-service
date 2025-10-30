package com.finclickai.banking_insight_service.aiSummary;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.Map;

@Service
public class AiSummaryService {
    private final AnalyticsService analyticsService;
    private final ChatModel chatModel;
    @Autowired
    public AiSummaryService(AnalyticsService analyticsService, ChatModel chatModel) {
        this.analyticsService = analyticsService;
        this.chatModel = chatModel;
    }

    public String generateDailySummary() {
        Map<String, Object> stats = analyticsService.getSummaryStats();

        String prompt = """
            Generate a short summary of today's app activity.
            Here are the stats:
            %s
            Format it like: "Today, X users visited the app. Y and Z were the most used components, while average time spent per page increased by N%%."
            """.formatted(stats);

        ChatResponse response = chatModel.call(new Prompt(prompt));
        return response.getResult().getOutput().getContent();
    }
}
