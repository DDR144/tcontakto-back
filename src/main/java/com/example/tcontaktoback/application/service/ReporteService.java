package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.infrastructure.export.ExcelExporter;
import com.example.tcontaktoback.infrastructure.persistence.entity.PrestamoEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.PrestamoRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

import java.io.IOException;
import java.time.LocalDate;
import java.util.List;

@Service
@RequiredArgsConstructor
public class ReporteService {

    private final PrestamoRepository prestamoRepo;
    private final ExcelExporter excelExporter;

    public byte[] generarReporteExcel(
            LocalDate fechaDesde,
            LocalDate fechaHasta,
            Integer ejecutivoId,
            String estado
    ) throws IOException {
        Specification<PrestamoEntity> spec = Specification.where(null);

        if (fechaDesde != null) {
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("fechaRegistro"), fechaDesde));
        }
        if (fechaHasta != null) {
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("fechaRegistro"), fechaHasta));
        }
        if (ejecutivoId != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("usuario").get("id"), ejecutivoId));
        }
        if (estado != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("estado").as(String.class), estado));
        }

        List<PrestamoEntity> prestamos = prestamoRepo.findAll(spec);
        return excelExporter.exportarPrestamos(prestamos);
    }

    public List<com.example.tcontaktoback.interfaces.dto.PrestamoResponse> obtenerReporteVentas(
            LocalDate fechaDesde,
            LocalDate fechaHasta,
            Integer ejecutivoId,
            String estado
    ) {
        Specification<PrestamoEntity> spec = Specification.where(null);

        if (fechaDesde != null) {
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("fechaRegistro"), fechaDesde));
        }
        if (fechaHasta != null) {
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("fechaRegistro"), fechaHasta));
        }
        if (ejecutivoId != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("usuario").get("id"), ejecutivoId));
        }
        if (estado != null && !estado.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("estado").as(String.class), estado));
        }

        List<PrestamoEntity> prestamos = prestamoRepo.findAll(spec);
        return prestamos.stream().map(p -> com.example.tcontaktoback.interfaces.dto.PrestamoResponse.builder()
                .id_prestamo(p.getId())
                .cliente(com.example.tcontaktoback.interfaces.dto.PrestamoResponse.ClienteSummaryDTO.builder()
                        .id(p.getCliente().getId())
                        .nombre(p.getCliente().getNombre())
                        .dni(p.getCliente().getDni())
                        .build())
                .ejecutivo(com.example.tcontaktoback.interfaces.dto.PrestamoResponse.EjecutivoSummaryDTO.builder()
                        .id(p.getUsuario().getId())
                        .nombre(p.getUsuario().getNombre())
                        .build())
                .monto(p.getMonto())
                .banco(p.getBanco())
                .estado(p.getEstado())
                .fechaRegistro(p.getFechaRegistro())
                .build()).collect(java.util.stream.Collectors.toList());
    }
}
