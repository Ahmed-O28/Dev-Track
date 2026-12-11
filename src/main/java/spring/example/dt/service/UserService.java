package spring.example.dt.service;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpHeaders;
import org.springframework.http.HttpStatus;
import org.springframework.http.HttpStatusCode;
import org.springframework.http.ResponseEntity;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;
import spring.example.dt.model.Users;
import spring.example.dt.repository.UserRepository;
import spring.example.dt.security.JwtUtil;

import java.util.List;
import java.util.Optional;

@Service
public class UserService {
    @Autowired
    private UserRepository repo;

    @Autowired
    private JwtUtil jwtservice;

    @Autowired
    private PasswordEncoder pwencoder;

    public List<Users> getusers(){
        return repo.findAll();
    }

    public ResponseEntity<String> login(Users user)
    {
        String email = user.getEmail();
        Optional<Object> existingUsr=repo.findByEmail(email);

        if(repo.findByEmail(email).isPresent())
        {
            if(existingUsr.isPresent()){
                Users ex = (Users) existingUsr.get();
                if(pwencoder.matches(user.getPassword(),ex.getPassword())) {
                    String token = jwtservice.generateToken(ex.getName());
                    return new ResponseEntity<>(token, HttpStatus.CREATED);
                }
                else {
                    return new ResponseEntity<>("Invalid Password", HttpStatus.UNAUTHORIZED);
                }
            }
            else {
                return new ResponseEntity<>("User not found ,Register first", HttpStatus.UNAUTHORIZED);
            }
        }
        else {
            return new ResponseEntity<>("User not found ,Register first", HttpStatus.CONFLICT);
        }
    }

    public ResponseEntity<String> register(Users user) {
        String email=user.getEmail();
        if(repo.findByEmail(email).isPresent()){
            return new ResponseEntity<>("User Already Exists", HttpStatus.CONFLICT);
        }
        else{
            user.setPassword(pwencoder.encode(user.getPassword()));
            repo.save(user);
            return new ResponseEntity<>("User Registered Successfully",HttpStatus.CREATED);
        }
    }
}
