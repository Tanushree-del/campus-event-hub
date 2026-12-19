package com.campus.eventhub.repository;

import com.campus.eventhub.model.Event;
import com.campus.eventhub.model.enums.EventStatus;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;

public interface EventRepository extends MongoRepository<Event, String> {
    List<Event> findByStatus(EventStatus status);
}
