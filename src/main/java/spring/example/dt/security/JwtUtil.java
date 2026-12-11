package spring.example.dt.security;

import io.jsonwebtoken.JwtException;
import io.jsonwebtoken.Jwts;
import io.jsonwebtoken.SignatureAlgorithm;
import io.jsonwebtoken.security.Keys;
import org.apache.logging.log4j.util.Base64Util;
import org.springframework.context.annotation.Bean;
import org.springframework.stereotype.Component;

import javax.crypto.SecretKey;
import java.nio.charset.StandardCharsets;
import java.security.Key;
import java.util.Base64;
import java.util.Date;

@Component
public class JwtUtil {
    private final String secret= "Hello,  This is the cryptographicallyacuthorisationsjkfluoe  iveckklwpooeo not only but also key"; //a string
    private final long EXPIRATION=1000*60;
    private final Key secretKey = Keys.hmacShaKeyFor(secret.getBytes(StandardCharsets.UTF_8)); //sha uses bytes so convert string to bytes


    public String generateToken(String Username){
        String token = Jwts.builder()
                .subject(Username)
                .issuedAt(new Date(System.currentTimeMillis()))
                .expiration(new Date(System.currentTimeMillis()+EXPIRATION))
                .signWith(secretKey, SignatureAlgorithm.HS256)
                .compact();
        return token;
    }


    public boolean validateToken(String token){
        try{
            if(token!=null){
                Jwts.parser()
                        .verifyWith((SecretKey) secretKey) //here set our secretkey we used for the respective token
                        .build() //build that claim(the token along with the secret key)
                        .parseSignedClaims(token)//(parse and verify the built token+secretkey -claim)
                        .getPayload()
                        .getSubject(); //to get the info
                return true;
            }
            else{
                return false;
            }
        }
        catch(JwtException e){
            return false;
        }
    }
    public String extractEmail(String token){
        if(token !=null){
            return Jwts.parser()
                    .verifyWith((SecretKey) secretKey)
                    .build()
                    .parseSignedClaims(token)
                    .getPayload()
                    .getSubject();
        }
        else {
            return null;
        }
    }
}
