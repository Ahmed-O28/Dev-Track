package spring.example.dt.model;

import jakarta.persistence.*;
import spring.example.dt.model.TopicStatus;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name="topic")
public class Topic {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String title;
    private String description;
    private TopicStatus status;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name="domain_id")
    private Domain domain;
    @OneToMany(mappedBy = "topic")
    private List<Note> notes;


}