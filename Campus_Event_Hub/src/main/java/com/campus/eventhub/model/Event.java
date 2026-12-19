package com.campus.eventhub.model;

import com.campus.eventhub.model.enums.EventStatus;
import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "events")
public class Event {
    @Id
    private String id;
    private String title;
    private String description;
    private String venue;
    private LocalDateTime eventDate;
    private int capacity;

    @Builder.Default
    private int registeredCount = 0;

    private String organizerId;

    @Builder.Default
    private EventStatus status = EventStatus.UPCOMING;
}
