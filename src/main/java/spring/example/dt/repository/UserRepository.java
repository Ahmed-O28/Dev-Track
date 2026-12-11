package spring.example.dt.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import spring.example.dt.model.Users;

import java.util.List;
import java.util.Optional;

public interface UserRepository extends JpaRepository<Users,Integer>
{


    Optional<Object> findByEmail(String email);

    List<Users> email(String email);
}
