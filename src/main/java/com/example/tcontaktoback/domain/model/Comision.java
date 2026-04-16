package com.example.tcontaktoback.domain.model;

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
public class Comision {
    private Integer id;
    private Prestamo prestamo;
    private BigDecimal porcentaje;
    private BigDecimal monto;
    private LocalDate fecha;
}
