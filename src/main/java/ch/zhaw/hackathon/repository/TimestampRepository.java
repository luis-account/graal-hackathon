package ch.zhaw.hackathon.repository;

import ch.zhaw.hackathon.model.TimestampEntry;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

@Repository // Marks this as a Spring component for database operations
public interface TimestampRepository extends JpaRepository<TimestampEntry, Long> {
    // That's it! Spring Data JPA provides the methods.
}
