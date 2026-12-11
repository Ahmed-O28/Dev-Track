package spring.example.dt.model;

import jakarta.persistence.Column;
import jakarta.persistence.Entity;
import jakarta.persistence.Id;
import lombok.Data;

@Data
@Entity(name="Users")
public class Users {
    @Id
    private Integer id;
    private String name;
    private String email;
    private String password;


}
