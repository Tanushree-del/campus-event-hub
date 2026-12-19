package com.campus.eventhub.repository;

import com.campus.eventhub.model.Registration;
import org.springframework.data.mongodb.repository.MongoRepository;
import java.util.List;
import java.util.Optional;

public interface RegistrationRepository extends MongoRepository<Registration, String> {
    boolean existsByEventIdAndStudentId(String eventId, String studentId);
    Optional<Registration> findByTicketCode(String ticketCode);
    List<Registration> findByStudentId(String studentId);
}
