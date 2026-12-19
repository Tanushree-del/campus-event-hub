package com.campus.eventhub.controller;

import com.campus.eventhub.dto.CreateEventRequest;
import com.campus.eventhub.model.Event;
import com.campus.eventhub.service.EventService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/events")
@RequiredArgsConstructor
@Tag(name = "Events", description = "Campus event creation, discovery, and cancellation")
public class EventController {

    private final EventService eventService;

    @PostMapping
    @Operation(summary = "Create a new event (requires active ORGANIZER or ADMIN)")
    public ResponseEntity<Event> createEvent(@Valid @RequestBody CreateEventRequest request) {
        return ResponseEntity.status(HttpStatus.CREATED).body(eventService.createEvent(request));
    }

    @GetMapping
    @Operation(summary = "List all events or filter by upcoming events only")
    public ResponseEntity<List<Event>> getAllEvents(
            @RequestParam(defaultValue = "false") boolean upcomingOnly) {
        return ResponseEntity.ok(eventService.getAllEvents(upcomingOnly));
    }

    @GetMapping("/{id}")
    @Operation(summary = "Get event details by ID")
    public ResponseEntity<Event> getEventById(@PathVariable String id) {
        return ResponseEntity.ok(eventService.getEventById(id));
    }

    @PatchMapping("/{id}/cancel")
    @Operation(summary = "Cancel an existing event")
    public ResponseEntity<Event> cancelEvent(@PathVariable String id) {
        return ResponseEntity.ok(eventService.cancelEvent(id));
    }
}
