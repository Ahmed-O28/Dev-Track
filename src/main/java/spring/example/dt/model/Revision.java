package spring.example.dt.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;


@Entity(name = "revision")
public class Revision{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;
    private String question;
    private String answer;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
    @ManyToOne
    @JoinColumn(name="domain_id")
    private Domain domain;
}