package com.campus.eventhub.dto;

import jakarta.validation.constraints.Future;
import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotBlank;
import jakarta.validation.constraints.NotNull;
import java.time.LocalDateTime;

public record CreateEventRequest(
        @NotBlank(message = "Event title is required") String title,
        String description,
        @NotBlank(message = "Venue is required") String venue,
        @NotNull(message = "Event date is required") @Future(message = "Event date must be in the future") LocalDateTime eventDate,
        @Min(value = 1, message = "Capacity must be at least 1") int capacity,
        @NotBlank(message = "Organizer ID is required") String organizerId
) {}

