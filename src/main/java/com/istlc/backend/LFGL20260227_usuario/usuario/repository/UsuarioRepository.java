package com.istlc.backend.LFGL20260227_usuario.usuario.repository;

import com.istlc.backend.LFGL20260227_usuario.usuario.entity.Usuario;
import org.springframework.data.jpa.repository.JpaRepository;

import java.util.Optional;

public interface UsuarioRepository extends JpaRepository<Usuario, Long> {
    boolean existsByCorreo(String correo);
    Optional<Usuario> findByCorreo(String correo);
}

