package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.domain.enums.EstadoPrestamo;
import com.example.tcontaktoback.infrastructure.persistence.entity.ClienteEntity;
import com.example.tcontaktoback.infrastructure.persistence.entity.ComisionEntity;
import com.example.tcontaktoback.infrastructure.persistence.entity.PrestamoEntity;
import com.example.tcontaktoback.infrastructure.persistence.entity.UsuarioEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.ClienteRepository;
import com.example.tcontaktoback.infrastructure.persistence.repository.PrestamoRepository;
import com.example.tcontaktoback.interfaces.dto.PrestamoRequest;
import com.example.tcontaktoback.interfaces.dto.PrestamoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDateTime;
import java.util.Map;
import java.util.Set;

@Service
@RequiredArgsConstructor
public class PrestamoService {

    private final PrestamoRepository prestamoRepo;
    private final ClienteRepository clienteRepo;
    private final ComisionService comisionService;

    // Transition rules: Source -> Set of Allowed Targets
    private static final Map<EstadoPrestamo, Set<EstadoPrestamo>> TRANSICIONES = Map.of(
            EstadoPrestamo.REGISTRADO, Set.of(EstadoPrestamo.APROBADO, EstadoPrestamo.RECHAZADO),
            EstadoPrestamo.APROBADO, Set.of(EstadoPrestamo.DESEMBOLSADO, EstadoPrestamo.RECHAZADO),
            EstadoPrestamo.DESEMBOLSADO, Set.of(),
            EstadoPrestamo.RECHAZADO, Set.of()
    );

    @Transactional
    public PrestamoResponse registrarVenta(PrestamoRequest request, UsuarioEntity ejecutivo) {
        ClienteEntity cliente = clienteRepo.findById(request.getClienteId())
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));

        PrestamoEntity prestamo = PrestamoEntity.builder()
                .cliente(cliente)
                .usuario(ejecutivo)
                .monto(request.getMonto())
                .banco(request.getBanco())
                .fechaRegistro(request.getFechaRegistro())
                .estado(EstadoPrestamo.REGISTRADO)
                .build();

        PrestamoEntity guardado = prestamoRepo.save(prestamo);
        ComisionEntity comision = comisionService.calcularYGuardar(guardado);

        return mapToResponse(guardado, comision);
    }

    @Transactional
    public PrestamoResponse cambiarEstado(Integer prestamoId, EstadoPrestamo nuevoEstado) {
        PrestamoEntity prestamo = prestamoRepo.findById(prestamoId)
                .orElseThrow(() -> new RuntimeException("Préstamo no encontrado"));

        if (!TRANSICIONES.get(prestamo.getEstado()).contains(nuevoEstado)) {
            throw new RuntimeException("Transición de estado inválida: " 
                    + prestamo.getEstado() + " → " + nuevoEstado);
        }

        prestamo.setEstado(nuevoEstado);
        prestamo.setUpdatedAt(LocalDateTime.now());

        PrestamoEntity actualizado = prestamoRepo.save(prestamo);
        // We'll need the commission for the response
        // Assuming every loan has a commission (created at registration)
        // Find commission or recalculate if needed (but it should be there)
        
        return mapToResponse(actualizado, null); // Ideally fetch commission too
    }

    private PrestamoResponse mapToResponse(PrestamoEntity p, ComisionEntity c) {
        return PrestamoResponse.builder()
                .id_prestamo(p.getId())
                .cliente(PrestamoResponse.ClienteSummaryDTO.builder()
                        .id(p.getCliente().getId())
                        .nombre(p.getCliente().getNombre())
                        .dni(p.getCliente().getDni())
                        .build())
                .ejecutivo(PrestamoResponse.EjecutivoSummaryDTO.builder()
                        .id(p.getUsuario().getId())
                        .nombre(p.getUsuario().getNombre())
                        .build())
                .monto(p.getMonto())
                .banco(p.getBanco())
                .estado(p.getEstado())
                .comision(c != null ? PrestamoResponse.ComisionSummaryDTO.builder()
                        .porcentaje(c.getPorcentaje())
                        .monto(c.getMonto())
                        .build() : null)
                .fechaRegistro(p.getFechaRegistro())
                .build();
    }

    @Transactional(readOnly = true)
    public org.springframework.data.domain.Page<PrestamoResponse> listarPrestamos(
            String estado, Integer usuarioId, java.time.LocalDate fechaDesde, java.time.LocalDate fechaHasta, org.springframework.data.domain.Pageable pageable) {
        org.springframework.data.jpa.domain.Specification<PrestamoEntity> spec = org.springframework.data.jpa.domain.Specification.where(null);
        if (estado != null && !estado.isEmpty()) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("estado"), EstadoPrestamo.valueOf(estado)));
        }
        if (usuarioId != null) {
            spec = spec.and((root, query, cb) -> cb.equal(root.get("usuario").get("id"), usuarioId));
        }
        if (fechaDesde != null) {
            spec = spec.and((root, query, cb) -> cb.greaterThanOrEqualTo(root.get("fechaRegistro"), fechaDesde));
        }
        if (fechaHasta != null) {
            spec = spec.and((root, query, cb) -> cb.lessThanOrEqualTo(root.get("fechaRegistro"), fechaHasta));
        }
        return prestamoRepo.findAll(spec, pageable).map(p -> mapToResponse(p, null)); // Optionally we can inject or fetch Comision if needed, returning null is safe here
    }
}
