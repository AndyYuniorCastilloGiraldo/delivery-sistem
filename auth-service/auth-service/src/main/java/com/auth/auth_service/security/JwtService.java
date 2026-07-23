package com.auth.auth_service.security;

import io.jsonwebtoken.*;
import io.jsonwebtoken.security.Keys;
import org.springframework.stereotype.Service;

import javax.crypto.SecretKey;
import java.util.Date;


@Service
public class JwtService {


    private static final String SECRET_KEY =
            "mySecretKeyMySecretKeyMySecretKey123456";


    private final SecretKey key =
            Keys.hmacShaKeyFor(SECRET_KEY.getBytes());


    private final long EXPIRATION_TIME = 86400000; 
    // se acabara en 24 horas



    public String generateToken(String email){


        return Jwts.builder()
                .subject(email)
                .issuedAt(new Date())
                .expiration(
                        new Date(
                                System.currentTimeMillis()
                                + EXPIRATION_TIME
                        )
                )
                .signWith(key)
                .compact();
    }



    public String extractEmail(String token){

        return Jwts.parser()
                .verifyWith(key)
                .build()
                .parseSignedClaims(token)
                .getPayload()
                .getSubject();
    }



    public boolean validateToken(String token){


        try {

            Jwts.parser()
                    .verifyWith(key)
                    .build()
                    .parseSignedClaims(token);

            return true;


        } catch (JwtException e){

            return false;
        }

    }

}