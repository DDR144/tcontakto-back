package com.example.tcontaktoback.domain.model;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Usuario {
    private Integer id;
    private String nombre;
    private String correo;
    private String password;
    private Rol rol;
    private boolean activo;
    private LocalDateTime createdAt;
}
