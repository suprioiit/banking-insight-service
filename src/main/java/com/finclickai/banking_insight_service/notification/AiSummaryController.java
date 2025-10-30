package com.finclickai.banking_insight_service.notification;

import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.Parameter;
import io.swagger.v3.oas.annotations.media.Content;
import io.swagger.v3.oas.annotations.responses.ApiResponse;
import io.swagger.v3.oas.annotations.tags.Tag;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/summary")
@Tag(name = "Notification", description = "Endpoints for AI-generated analytics summaries and notifications")
public class AiSummaryController {

    private final NotificationService notificationService;

    @Autowired
    public AiSummaryController(NotificationService notificationService) {
        this.notificationService = notificationService;
    }

    @Operation(
        summary = "Send summary notification email",
        description = "Sends an AI-generated daily analytics summary to the specified email address.",
        parameters = {
            @Parameter(
                name = "email",
                description = "Recipient email address to send the summary to",
                required = true,
                example = "user@example.com"
            )
        },
        responses = {
            @ApiResponse(responseCode = "200", description = "Notification sent successfully"),
            @ApiResponse(responseCode = "400", description = "Invalid email parameter", content = @Content),
            @ApiResponse(responseCode = "500", description = "Internal server error", content = @Content)
        }
    )
    @PostMapping("/notify")
    public ResponseEntity<String> sendSummaryNotification(@RequestParam String email) {
        String summary = "AI Summary: User engagement increased by 25% today!";
        notificationService.sendLoanInterestMail(email, "Daily Analytics Update", summary);
        return ResponseEntity.ok("Notification sent successfully!");
    }
}
