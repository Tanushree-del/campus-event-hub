package com.campus.eventhub.controller;

import com.campus.eventhub.dto.RegisterEventRequest;
import com.campus.eventhub.model.Registration;
import com.campus.eventhub.service.RegistrationService;
import io.swagger.v3.oas.annotations.Operation;
import io.swagger.v3.oas.annotations.tags.Tag;
import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/registrations")
@RequiredArgsConstructor
@Tag(name = "Registrations & Check-In", description = "Ticket booking, student ticket lookup, and event check-in")
public class RegistrationController {

    private final RegistrationService registrationService;

    @PostMapping
    @Operation(summary = "Register a student for an event and issue a ticket code")
    public ResponseEntity<Registration> registerStudent(@Valid @RequestBody RegisterEventRequest request) {
        Registration registration = registrationService.registerStudent(request.eventId(), request.studentId());
        return ResponseEntity.status(HttpStatus.CREATED).body(registration);
    }

    @PatchMapping("/{ticketCode}/check-in")
    @Operation(summary = "Check in a student ticket on event day using ticketCode")
    public ResponseEntity<Registration> checkInTicket(@PathVariable String ticketCode) {
        return ResponseEntity.ok(registrationService.checkInTicket(ticketCode));
    }

    @GetMapping("/student/{studentId}")
    @Operation(summary = "Get all tickets registered by a specific student")
    public ResponseEntity<List<Registration>> getStudentTickets(@PathVariable String studentId) {
        return ResponseEntity.ok(registrationService.getStudentTickets(studentId));
    }
}
