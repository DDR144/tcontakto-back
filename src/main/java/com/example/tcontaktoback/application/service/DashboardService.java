package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.domain.enums.EstadoPrestamo;
import com.example.tcontaktoback.infrastructure.persistence.repository.ComisionRepository;
import com.example.tcontaktoback.infrastructure.persistence.repository.PrestamoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;

import java.math.BigDecimal;
import java.util.HashMap;
import java.util.Map;

@Service
@RequiredArgsConstructor
public class DashboardService {

    private final PrestamoRepository prestamoRepo;
    private final ComisionRepository comisionRepo;

    public Map<String, Object> obtenerKPIS() {
        Map<String, Object> kpis = new HashMap<>();

        long totalVentas = prestamoRepo.count();
        BigDecimal montoTotalDesembolsado = prestamoRepo.findAll().stream()
                .filter(p -> p.getEstado() == EstadoPrestamo.DESEMBOLSADO)
                .map(p -> p.getMonto())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        BigDecimal comisionesTotales = comisionRepo.findAll().stream()
                .map(c -> c.getMonto())
                .reduce(BigDecimal.ZERO, BigDecimal::add);

        long desembolsados = prestamoRepo.findAll().stream()
                .filter(p -> p.getEstado() == EstadoPrestamo.DESEMBOLSADO)
                .count();
        
        double tasaAprobacion = totalVentas > 0 ? (double) desembolsados / totalVentas * 100 : 0;

        kpis.put("totalVentas", totalVentas);
        kpis.put("montoTotalDesembolsado", montoTotalDesembolsado);
        kpis.put("comisionesTotales", comisionesTotales);
        kpis.put("tasaAprobacion", Math.round(tasaAprobacion * 10.0) / 10.0);

        return kpis;
    }
}
