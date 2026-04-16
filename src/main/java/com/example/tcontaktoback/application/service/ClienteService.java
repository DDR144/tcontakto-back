package com.example.tcontaktoback.application.service;

import com.example.tcontaktoback.infrastructure.persistence.entity.ClienteEntity;
import com.example.tcontaktoback.infrastructure.persistence.repository.ClienteRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

@Service
@RequiredArgsConstructor
public class ClienteService {

    private final ClienteRepository clienteRepository;

    public Page<ClienteEntity> listarClientes(Pageable pageable) {
        return clienteRepository.findAll(pageable);
    }

    public ClienteEntity obtenerPorId(Integer id) {
        return clienteRepository.findById(id)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado"));
    }

    public ClienteEntity obtenerPorDni(String dni) {
        return clienteRepository.findByDni(dni)
                .orElseThrow(() -> new RuntimeException("Cliente no encontrado con DNI: " + dni));
    }

    @Transactional
    public ClienteEntity registrarCliente(ClienteEntity cliente) {
        if (clienteRepository.existsByDni(cliente.getDni())) {
            throw new RuntimeException("El DNI ya existe en el sistema");
        }
        return clienteRepository.save(cliente);
    }

    @Transactional
    public ClienteEntity actualizarCliente(Integer id, ClienteEntity datosActualizados) {
        ClienteEntity cliente = obtenerPorId(id);
        cliente.setNombre(datosActualizados.getNombre());
        cliente.setTelefono(datosActualizados.getTelefono());
        cliente.setDireccion(datosActualizados.getDireccion());
        return clienteRepository.save(cliente);
    }
}
