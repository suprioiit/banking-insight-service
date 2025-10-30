package com.finclickai.banking_insight_service.aiSummary;

import lombok.RequiredArgsConstructor;
import org.springframework.ai.chat.model.ChatModel;
import org.springframework.ai.chat.model.ChatResponse;
import org.springframework.ai.chat.prompt.Prompt;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Map;

@Service
public class AiRecommendationService {

    private final AnalyticsService analyticsService;
    private final ChatModel chatModel;
    @Autowired
    AiRecommendationService(AnalyticsService analyticsService,ChatModel chatModel){
        this.analyticsService = analyticsService;
        this.chatModel = chatModel;
    }

    public String generateRecommendations() {
        List<Map<String, Object>> engagementStats = analyticsService.getComponentEngagement();

        String prompt = """
            Analyze the following frontend component engagement data and suggest
            which UI parts might need improvement.

            Provide clear, human-readable UX improvement ideas.
            Example output:
            "Users spend less time on Dashboard — consider simplifying layout or improving loading speed."

            Data:
            %s
            """.formatted(engagementStats);

        ChatResponse response = chatModel.call(new Prompt(prompt));
        return response.getResult().getOutput().getContent();
    }
}
