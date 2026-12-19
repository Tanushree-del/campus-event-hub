package com.campus.eventhub.service;

import com.campus.eventhub.dto.CreateEventRequest;
import com.campus.eventhub.exception.BadRequestException;
import com.campus.eventhub.exception.ResourceNotFoundException;
import com.campus.eventhub.model.Event;
import com.campus.eventhub.model.enums.EventStatus;
import com.campus.eventhub.model.enums.Role;
import com.campus.eventhub.model.User;
import com.campus.eventhub.repository.EventRepository;
import com.campus.eventhub.repository.UserRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
@RequiredArgsConstructor
public class EventService {

    private final EventRepository eventRepository;
    private final UserRepository userRepository;

    public Event createEvent(CreateEventRequest request) {
        User organizer = userRepository.findById(request.organizerId())
                .orElseThrow(() -> new ResourceNotFoundException("Organizer not found"));

        if (!organizer.isActive() || (organizer.getRole() != Role.ORGANIZER && organizer.getRole() != Role.ADMIN)) {
            throw new BadRequestException("Only active organizers or admins can create events");
        }

        Event event = Event.builder()
                .title(request.title().trim())
                .description(request.description())
                .venue(request.venue().trim())
                .eventDate(request.eventDate())
                .capacity(request.capacity())
                .registeredCount(0)
                .organizerId(organizer.getId())
                .status(EventStatus.UPCOMING)
                .build();

        return eventRepository.save(event);
    }

    public List<Event> getAllEvents(boolean upcomingOnly) {
        if (upcomingOnly) {
            return eventRepository.findByStatus(EventStatus.UPCOMING);
        }
        return eventRepository.findAll();
    }

    public Event getEventById(String id) {
        return eventRepository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Event not found with id: " + id));
    }

    public Event cancelEvent(String id) {
        Event event = getEventById(id);
        if (event.getStatus() == EventStatus.CANCELLED) {
            throw new BadRequestException("Event is already cancelled");
        }
        event.setStatus(EventStatus.CANCELLED);
        return eventRepository.save(event);
    }
}
