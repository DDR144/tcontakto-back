package com.example.tcontaktoback.infrastructure.web;

import com.example.tcontaktoback.application.service.ClienteService;
import com.example.tcontaktoback.infrastructure.persistence.entity.ClienteEntity;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/clientes")
@RequiredArgsConstructor
public class ClienteController {

    private final ClienteService clienteService;

    @GetMapping
    public ResponseEntity<Page<ClienteEntity>> listarClientes(Pageable pageable) {
        return ResponseEntity.ok(clienteService.listarClientes(pageable));
    }

    @GetMapping("/{id}")
    public ResponseEntity<ClienteEntity> obtenerPorId(@PathVariable Integer id) {
        return ResponseEntity.ok(clienteService.obtenerPorId(id));
    }

    @GetMapping("/dni/{dni}")
    public ResponseEntity<ClienteEntity> obtenerPorDni(@PathVariable String dni) {
        return ResponseEntity.ok(clienteService.obtenerPorDni(dni));
    }

    @PostMapping
    public ResponseEntity<ClienteEntity> registrarCliente(@RequestBody ClienteEntity cliente) {
        return ResponseEntity.status(HttpStatus.CREATED).body(clienteService.registrarCliente(cliente));
    }

    @PutMapping("/{id}")
    public ResponseEntity<ClienteEntity> actualizarCliente(@PathVariable Integer id, @RequestBody ClienteEntity cliente) {
        return ResponseEntity.ok(clienteService.actualizarCliente(id, cliente));
    }
}
