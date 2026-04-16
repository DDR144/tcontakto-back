package com.example.tcontaktoback.infrastructure.persistence.repository;

import com.example.tcontaktoback.infrastructure.persistence.entity.ConfiguracionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ConfiguracionRepository extends JpaRepository<ConfiguracionEntity, Integer> {
    Optional<ConfiguracionEntity> findByClave(String clave);
}
