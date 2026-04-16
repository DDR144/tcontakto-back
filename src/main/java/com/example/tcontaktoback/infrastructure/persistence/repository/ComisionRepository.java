package com.example.tcontaktoback.infrastructure.persistence.repository;

import com.example.tcontaktoback.infrastructure.persistence.entity.ComisionEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface ComisionRepository extends JpaRepository<ComisionEntity, Integer> {
    Optional<ComisionEntity> findByPrestamoId(Integer prestamoId);
}
