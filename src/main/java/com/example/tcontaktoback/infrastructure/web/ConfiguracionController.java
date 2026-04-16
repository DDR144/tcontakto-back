package com.example.tcontaktoback.infrastructure.web;

import com.example.tcontaktoback.infrastructure.persistence.entity.ConfiguracionEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.ConfiguracionRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/configuracion")
@RequiredArgsConstructor
public class ConfiguracionController {

    private final ConfiguracionRepository configuracionRepo;

    @GetMapping("/comision")
    public ResponseEntity<ConfiguracionEntity> obtenerConfiguracionComision() {
        return ResponseEntity.ok(
                configuracionRepo.findByClave("PORCENTAJE_COMISION")
                        .orElseThrow(() -> new RuntimeException("Configuración no encontrada"))
        );
    }

    @PutMapping("/comision")
    public ResponseEntity<ConfiguracionEntity> actualizarConfiguracionComision(@RequestBody String nuevoValor) {
        ConfiguracionEntity config = configuracionRepo.findByClave("PORCENTAJE_COMISION")
                .orElseThrow(() -> new RuntimeException("Configuración no encontrada"));
        config.setValor(nuevoValor);
        return ResponseEntity.ok(configuracionRepo.save(config));
    }
}
