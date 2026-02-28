package com.istlc.backend.LFGL20260227_usuario.rol.repository;

import com.istlc.backend.LFGL20260227_usuario.rol.entity.Rol;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface RolRepository extends JpaRepository<Rol, Long> {
    Optional<Rol> findByNombre(String nombre);
}
