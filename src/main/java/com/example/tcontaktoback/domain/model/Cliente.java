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
public class Cliente {
    private Integer id;
    private String nombre;
    private String dni;
    private String telefono;
    private String direccion;
    private LocalDateTime createdAt;
}
