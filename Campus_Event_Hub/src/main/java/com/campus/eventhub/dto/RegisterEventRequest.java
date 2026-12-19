package com.campus.eventhub.dto;

import jakarta.validation.constraints.NotBlank;

public record RegisterEventRequest(
        @NotBlank(message = "Event ID is required") String eventId,
        @NotBlank(message = "Student ID is required") String studentId
) {}
