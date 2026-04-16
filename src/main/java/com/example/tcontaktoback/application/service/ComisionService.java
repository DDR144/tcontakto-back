package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.infrastructure.persistence.entity.ComisionEntity;
import com.example.tcontaktoback.infrastructure.persistence.entity.PrestamoEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.ComisionRepository;
import com.example.tcontaktoback.infrastructure.persistence.repository.ConfiguracionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.math.RoundingMode;
import java.time.LocalDate;

@Service
@RequiredArgsConstructor
public class ComisionService {

    private final ConfiguracionRepository configuracionRepo;
    private final ComisionRepository comisionRepo;

    public ComisionEntity calcularYGuardar(PrestamoEntity prestamo) {
        BigDecimal porcentaje = new BigDecimal(
                configuracionRepo.findByClave("PORCENTAJE_COMISION")
                        .orElseThrow(() -> new RuntimeException("Porcentaje de comisión no configurado"))
                        .getValor()
        );

        if (prestamo.getMonto().compareTo(BigDecimal.ZERO) <= 0) {
            throw new RuntimeException("Monto del préstamo inválido");
        }

        BigDecimal montoComision = prestamo.getMonto()
                .multiply(porcentaje)
                .divide(BigDecimal.valueOf(100), 2, RoundingMode.HALF_UP);

        ComisionEntity comision = ComisionEntity.builder()
                .prestamo(prestamo)
                .porcentaje(porcentaje)
                .monto(montoComision)
                .fecha(LocalDate.now())
                .build();

        return comisionRepo.save(comision);
    }
}
