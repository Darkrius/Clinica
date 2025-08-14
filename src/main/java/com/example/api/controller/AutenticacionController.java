package com.example.api.controller;


import com.example.api.domain.usuarios.DatosAutenticacion;
import com.example.api.domain.usuarios.Usuarios;
import com.example.api.infra.security.DatosTokenJwt;
import com.example.api.infra.security.TokenService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;


@RestController
@RequestMapping("/login")
public class AutenticacionController {


    @Autowired
    private TokenService tokenService;

    @Autowired
    private AuthenticationManager manager;


    @PostMapping
    public ResponseEntity iniciarsesion(@RequestBody @Valid DatosAutenticacion datos) {
        //token para el usuario
        var authenticationToken = new UsernamePasswordAuthenticationToken(datos.login(), datos.contrasena());
        var autentication = manager.authenticate(authenticationToken);

        var tokenJWT =  tokenService.generarToken((Usuarios) autentication.getPrincipal());


        return ResponseEntity.ok(new DatosTokenJwt(tokenJWT));
    }



}
