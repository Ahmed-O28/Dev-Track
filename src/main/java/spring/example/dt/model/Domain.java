package spring.example.dt.model;

import jakarta.persistence.*;

import java.time.LocalDateTime;
import java.util.List;

@Entity(name="domain")
public class Domain
{
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String name;
    private String description;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;

    @OneToMany(mappedBy = "domain")
    private List<Topic> topics;

    @OneToMany(mappedBy = "domain")
    private List<Revision> revisions;
}

//domain contains multiple topics and each topic contains multiple notes
//domain to topic is one to many
//topic to notes is one to many
//domain to revisions is one to many