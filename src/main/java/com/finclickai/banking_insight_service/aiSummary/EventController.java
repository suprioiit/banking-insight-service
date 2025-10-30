package com.finclickai.banking_insight_service.aiSummary;


import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/events")
@Tag(name = "Event Controller", description = "APIs for capturing and saving frontend events")
public class EventController {

    private final UserEventRepository repository;
    @Autowired
    public EventController(UserEventRepository userEventRepository){
        this.repository = userEventRepository;
    }

    @Operation(summary = "Save a new user event", description = "Receives an event from the frontend and stores it in PostgreSQL")
    @PostMapping
    public ResponseEntity<String> addEvent(@RequestBody UserEvent event) {
        System.out.println("Received JSON: " + event);
        System.out.println("Received JSON → " + event.toString());
        repository.save(event);
        return ResponseEntity.ok("Event saved successfully!");
    }

    @Operation(summary = "Fetch all events", description = "Retrieve all user events stored in the database")
    @GetMapping
    public ResponseEntity<?> getAllEvents() {
        return ResponseEntity.ok(repository.findAll());
    }
}
