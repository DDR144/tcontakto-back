package com.example.tcontaktoback.interfaces.dto;

import com.example.tcontaktoback.domain.enums.EstadoPrestamo;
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
public class PrestamoResponse {
    private Integer id_prestamo;
    private ClienteSummaryDTO cliente;
    private EjecutivoSummaryDTO ejecutivo;
    private BigDecimal monto;
    private String banco;
    private EstadoPrestamo estado;
    private ComisionSummaryDTO comision;
    private LocalDate fechaRegistro;

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ClienteSummaryDTO {
        private Integer id;
        private String nombre;
        private String dni;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class EjecutivoSummaryDTO {
        private Integer id;
        private String nombre;
    }

    @Data
    @Builder
    @NoArgsConstructor
    @AllArgsConstructor
    public static class ComisionSummaryDTO {
        private BigDecimal porcentaje;
        private BigDecimal monto;
    }
}
