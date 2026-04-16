package com.example.tcontaktoback.infrastructure.persistence.repository;

import com.example.tcontaktoback.infrastructure.persistence.entity.ClienteEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ClienteRepository extends JpaRepository<ClienteEntity, Integer> {
    Optional<ClienteEntity> findByDni(String dni);
    boolean existsByDni(String dni);
}
