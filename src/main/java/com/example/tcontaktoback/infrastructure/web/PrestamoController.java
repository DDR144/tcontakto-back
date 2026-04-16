package com.example.tcontaktoback.infrastructure.web;

import com.example.tcontaktoback.application.service.PrestamoService;
import com.example.tcontaktoback.domain.enums.EstadoPrestamo;
import com.example.tcontaktoback.infrastructure.persistence.entity.UsuarioEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.UsuarioRepository;
import com.example.tcontaktoback.interfaces.dto.PrestamoRequest;
import com.example.tcontaktoback.interfaces.dto.PrestamoResponse;
import lombok.RequiredArgsConstructor;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.core.userdetails.User;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/prestamos")
@RequiredArgsConstructor
public class PrestamoController {

    private final PrestamoService prestamoService;
    private final UsuarioRepository usuarioRepository;

    @PostMapping
    public ResponseEntity<PrestamoResponse> registrarVenta(@RequestBody PrestamoRequest request) {
        User user = (User) SecurityContextHolder.getContext().getAuthentication().getPrincipal();
        UsuarioEntity ejecutivo = usuarioRepository.findByCorreo(user.getUsername())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        return ResponseEntity.status(HttpStatus.CREATED)
                .body(prestamoService.registrarVenta(request, ejecutivo));
    }

    @PutMapping("/{id}/estado")
    public ResponseEntity<PrestamoResponse> cambiarEstado(
            @PathVariable Integer id,
            @RequestBody Map<String, String> body
    ) {
        EstadoPrestamo nuevoEstado = EstadoPrestamo.valueOf(body.get("nuevoEstado"));
        return ResponseEntity.ok(prestamoService.cambiarEstado(id, nuevoEstado));
    }

    @GetMapping
    public ResponseEntity<org.springframework.data.domain.Page<PrestamoResponse>> listarPrestamos(
            @RequestParam(required = false) String estado,
            @RequestParam(required = false) Integer usuarioId,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate fechaDesde,
            @RequestParam(required = false) @org.springframework.format.annotation.DateTimeFormat(iso = org.springframework.format.annotation.DateTimeFormat.ISO.DATE) java.time.LocalDate fechaHasta,
            org.springframework.data.domain.Pageable pageable
    ) {
        return ResponseEntity.ok(prestamoService.listarPrestamos(estado, usuarioId, fechaDesde, fechaHasta, pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<PrestamoResponse> obtenerPrestamo(@PathVariable Integer id) {
        // Implementarías esto en el service
        return ResponseEntity.notFound().build(); // Placeholder si la UI no lo necesita tan urgentemente
    }
}
