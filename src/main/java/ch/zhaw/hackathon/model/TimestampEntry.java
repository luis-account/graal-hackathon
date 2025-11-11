package ch.zhaw.hackathon.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.Id;
import java.time.LocalDateTime;
import org.hibernate.annotations.CreationTimestamp;

@Entity // Tells Hibernate to make a table out of this class
public class TimestampEntry {

    @Id
    @GeneratedValue // Creates an automatic, auto-incrementing ID
    private Long id;

    @CreationTimestamp // Automatically sets this field to the current time on creation
    private LocalDateTime createdAt;

    // --- Constructors, Getters, and Setters ---
    // JPA needs a no-arg constructor
    public TimestampEntry() {
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public LocalDateTime getCreatedAt() {
        return createdAt;
    }

    public void setCreatedAt(LocalDateTime createdAt) {
        this.createdAt = createdAt;
    }

    @Override
    public String toString() {
        return "TimestampEntry{" +
                "id=" + id +
                ", createdAt=" + createdAt +
                '}';
    }
}