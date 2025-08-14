package com.example.api.infra.security;


import com.auth0.jwt.JWT;
import com.auth0.jwt.algorithms.Algorithm;
import com.auth0.jwt.exceptions.JWTCreationException;
import com.auth0.jwt.exceptions.JWTVerificationException;
import com.example.api.domain.usuarios.Usuarios;
import org.springframework.beans.factory.annotation.Value;
import org.springframework.stereotype.Service;

import java.time.Instant;
import java.time.LocalDateTime;
import java.time.ZoneOffset;

@Service
public class TokenService {

    @Value("${api.security.token.secret}")
    private String secret;



    public String generarToken(Usuarios usuario){
        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return JWT.create()
                    //nombre del proyecto
                    .withIssuer("ApiJahir")
                    .withSubject(usuario.getLogin())
                    .withExpiresAt(Expiraciondetoken())
                    .sign(algoritmo);
        } catch (JWTCreationException exception){
            throw new RuntimeException("Error al generar el token", exception);
        }
    }



    private Instant Expiraciondetoken() {
        return LocalDateTime.now().plusHours(2).toInstant(ZoneOffset.of("-0500"));
    }


    public String getSubject(String tokenJWT){

        try {
            var algoritmo = Algorithm.HMAC256(secret);
            return  JWT.require(algoritmo)
                    //comparamos los dueños del token
                    .withIssuer("ApiJahir")
                    .build()
                    //vemos el toquen
                    .verify(tokenJWT)
                    //extramos el subject de la creacion
                    .getSubject();

        } catch (JWTVerificationException exception){
            throw new RuntimeException("TokenJWT invalido o expirado");
        }
    }
}
