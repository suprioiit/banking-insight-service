package com.finclickai.banking_insight_service.aiSummary;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.responses.ApiResponses;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/ai")

@Tag(name = "AI Analytics", description = "Endpoints powered by Spring AI for app insights")
public class AiController {

    private final AiSummaryService aiSummaryService;
    private final  AiRecommendationService aiRecommendationService;
    @Autowired
    public AiController (AiSummaryService aiSummaryService, AiRecommendationService aiRecommendationService) {
        this.aiSummaryService = aiSummaryService;

        this.aiRecommendationService = aiRecommendationService;
    }

    @Operation(summary = "Generate AI summary of user activity",
               description = "Returns a natural-language summary of aggregated user analytics data.")
    @ApiResponses({
        @ApiResponse(responseCode = "200", description = "Summary generated successfully"),
        @ApiResponse(responseCode = "500", description = "Error generating summary")
    })
    @GetMapping("/summary")
    public ResponseEntity<String> getSummary() {
        String summary = aiSummaryService.generateDailySummary();
        return ResponseEntity.ok(summary);
    }

    @Operation(
            summary = "Generate AI UX recommendations",
            description = "Returns human-friendly suggestions for improving UI/UX based on engagement stats."
    )
    @GetMapping("/recommendations")
    public ResponseEntity<String> getRecommendations() {
        return ResponseEntity.ok(aiRecommendationService.generateRecommendations());
    }
}
