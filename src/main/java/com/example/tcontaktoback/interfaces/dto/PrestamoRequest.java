package com.example.tcontaktoback.interfaces.dto;

import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

import java.math.BigDecimal;
import java.time.LocalDate;

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
public class PrestamoRequest {
    private Integer clienteId;
    private BigDecimal monto;
    private String banco;
    private LocalDate fechaRegistro;
}
