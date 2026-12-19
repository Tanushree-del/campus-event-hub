package com.campus.eventhub.service;

import com.campus.eventhub.model.enums.EventStatus;
import com.campus.eventhub.model.enums.Role;
import com.campus.eventhub.exception.BadRequestException;
import com.campus.eventhub.exception.ResourceNotFoundException;
import com.campus.eventhub.model.*;
import com.campus.eventhub.repository.*;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.time.LocalDateTime;
import java.util.List;
import java.util.UUID;

@Service
@RequiredArgsConstructor
public class RegistrationService {

    private final RegistrationRepository registrationRepository;
    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public Registration registerStudent(String eventId, String studentId) {
        User student = userRepository.findById(studentId)
                .orElseThrow(() -> new ResourceNotFoundException("Student not found"));

        if (!student.isActive() || student.getRole() != Role.STUDENT) {
            throw new BadRequestException("Only active students can register for events");
        }

        Event event = eventRepository.findById(eventId)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found"));

        if (event.getStatus() != EventStatus.UPCOMING) {
            throw new BadRequestException("Cannot register for a cancelled or completed event");
        }

        if (event.getRegisteredCount() >= event.getCapacity()) {
            throw new BadRequestException("Event has reached maximum seat capacity");
        }

        if (registrationRepository.existsByEventIdAndStudentId(eventId, studentId)) {
            throw new BadRequestException("Student is already registered for this event");
        }

        event.setRegisteredCount(event.getRegisteredCount() + 1);
        eventRepository.save(event);

        Registration registration = Registration.builder()
                .eventId(eventId)
                .studentId(studentId)
                .ticketCode("TKT-" + UUID.randomUUID().toString().substring(0, 8).toUpperCase())
                .registeredAt(LocalDateTime.now())
                .checkedIn(false)
                .build();

        return registrationRepository.save(registration);
    }

    public Registration checkInTicket(String ticketCode) {
        Registration registration = registrationRepository.findByTicketCode(ticketCode)
                .orElseThrow(() -> new ResourceNotFoundException("Invalid ticket code"));

        if (registration.isCheckedIn()) {
            throw new BadRequestException("Ticket is already checked in");
        }

        registration.setCheckedIn(true);
        return registrationRepository.save(registration);
    }

    public List<Registration> getStudentTickets(String studentId) {
        return registrationRepository.findByStudentId(studentId);
    }
}
