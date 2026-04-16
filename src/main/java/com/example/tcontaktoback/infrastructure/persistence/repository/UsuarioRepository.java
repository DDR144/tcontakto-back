package com.example.tcontaktoback.infrastructure.persistence.repository;

import com.example.tcontaktoback.infrastructure.persistence.entity.UsuarioEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.Optional;

@Repository
public interface UsuarioRepository extends JpaRepository<UsuarioEntity, Integer> {
    Optional<UsuarioEntity> findByCorreo(String correo);
    @Query("select u from UsuarioEntity u join fetch u.rol where u.correo = :correo")
    Optional<UsuarioEntity> findByCorreoWithRol(@Param("correo") String correo);
    boolean existsByCorreo(String correo);
}
