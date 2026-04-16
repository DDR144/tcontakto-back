package com.example.tcontaktoback.domain.model;

import com.example.tcontaktoback.domain.enums.EstadoPrestamo;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;
import java.time.LocalDateTime;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class Prestamo {
    private Integer id;
    private Cliente cliente;
    private Usuario usuario; // ejecutivo
    private BigDecimal monto;
    private String banco;
    private LocalDate fechaRegistro;
    private EstadoPrestamo estado;
    private LocalDateTime createdAt;
    private LocalDateTime updatedAt;
}
