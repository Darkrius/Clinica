package com.example.api.infra.security;


import com.example.api.domain.usuarios.UsuarioRepository;
import jakarta.servlet.FilterChain;
import jakarta.servlet.ServletException;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.stereotype.Component;
import org.springframework.web.filter.OncePerRequestFilter;

import java.io.IOException;

@Component
public class Securityfilter extends OncePerRequestFilter {


    @Autowired
    private UsuarioRepository usuarioRepository;


    @Autowired
    private TokenService tokenService;



    @Override
    protected void doFilterInternal(HttpServletRequest request, HttpServletResponse response, FilterChain filterChain) throws ServletException, IOException {
        var tokenJwt = recuperarToken(request);
        if (tokenJwt != null){
            var subject = tokenService.getSubject(tokenJwt);
            var usuario = usuarioRepository.findByLogin(subject);

            var authentication = new UsernamePasswordAuthenticationToken(usuario, null,usuario.getAuthorities());

            SecurityContextHolder.getContext().setAuthentication(authentication);


        }
        filterChain.doFilter(request,response);
    }

    private String recuperarToken(HttpServletRequest request) {

        var autherationHeader = request.getHeader("Authorization");
        if (autherationHeader != null){
            return autherationHeader.replace("Bearer ", "");
        }
        return null;
    }
}
