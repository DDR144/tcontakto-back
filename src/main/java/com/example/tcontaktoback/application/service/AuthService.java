package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.infrastructure.persistence.entity.UsuarioEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.UsuarioRepository;
import com.example.tcontaktoback.infrastructure.security.JwtService;
import com.example.tcontaktoback.interfaces.dto.LoginRequest;
import com.example.tcontaktoback.interfaces.dto.LoginResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.authority.SimpleGrantedAuthority;
import org.springframework.security.core.userdetails.User;
import org.springframework.stereotype.Service;

import java.util.Collections;

@Service
@RequiredArgsConstructor
public class AuthService {

    private final UsuarioRepository usuarioRepository;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;

    public LoginResponse login(LoginRequest request) {
        authenticationManager.authenticate(
                new UsernamePasswordAuthenticationToken(
                        request.getCorreo(),
                        request.getPassword()
                )
        );

        UsuarioEntity usuario = usuarioRepository.findByCorreoWithRol(request.getCorreo())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        String jwtToken = jwtService.generateToken(new User(
                usuario.getCorreo(),
                usuario.getPassword(),
                Collections.singletonList(new SimpleGrantedAuthority("ROLE_" + usuario.getRol().getNombre()))
        ));

        return LoginResponse.builder()
                .token(jwtToken)
                .usuario(LoginResponse.UsuarioSummaryDTO.builder()
                        .id(usuario.getId())
                        .nombre(usuario.getNombre())
                        .correo(usuario.getCorreo())
                        .rol(usuario.getRol().getNombre())
                        .build())
                .build();
    }
}
