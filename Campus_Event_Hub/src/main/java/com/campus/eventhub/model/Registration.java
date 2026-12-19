package com.campus.eventhub.model;

import lombok.*;
import org.springframework.data.annotation.Id;
import org.springframework.data.mongodb.core.index.Indexed;
import org.springframework.data.mongodb.core.mapping.Document;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@Document(collection = "registrations")
public class Registration {
    @Id
    private String id;
    private String eventId;
    private String studentId;

    @Indexed(unique = true)
    private String ticketCode;

    private LocalDateTime registeredAt;

    @Builder.Default
    private boolean checkedIn = false;
}
