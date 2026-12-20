package spring.example.dt.model;

import jakarta.persistence.*;
import org.springframework.cglib.core.Local;
import org.springframework.jmx.export.annotation.ManagedNotification;

import java.time.LocalDateTime;

@Entity(name="note")
public class Note{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String content;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name="topic_id")
    private Topic topic;
}