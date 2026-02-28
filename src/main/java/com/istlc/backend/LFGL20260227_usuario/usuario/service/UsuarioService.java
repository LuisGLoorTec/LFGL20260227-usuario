package com.istlc.backend.LFGL20260227_usuario.usuario.service;

import com.istlc.backend.LFGL20260227_usuario.usuario.dto.UsuarioDto;
import com.istlc.backend.LFGL20260227_usuario.usuario.entity.Usuario;
import com.istlc.backend.LFGL20260227_usuario.usuario.exception.ConfictException;
import com.istlc.backend.LFGL20260227_usuario.usuario.exception.ResourceNotFoundException;
import com.istlc.backend.LFGL20260227_usuario.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.istlc.backend.LFGL20260227_usuario.rol.entity.Rol;
import com.istlc.backend.LFGL20260227_usuario.rol.repository.RolRepository;
import com.istlc.backend.LFGL20260227_usuario.usuario.dto.UsuarioCreateDto;
import org.springframework.transaction.annotation.Transactional;

import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    private final UsuarioRepository repository;
    private final RolRepository rolRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository repository, RolRepository rolRepository,PasswordEncoder passwordEncoder) {
        this.repository = repository;
        this.rolRepository = rolRepository;
        this.passwordEncoder=passwordEncoder;
    }
    public Usuario crear(Usuario usuario) {
        return repository.save(usuario);
    }

    public List<Usuario> listar() {
        return repository.findAll();
    }

    public Usuario obtener(Long id) {
        return repository.findById(id)
                .orElseThrow(() -> new ResourceNotFoundException(
                        "Usuario con id " + id + " no existe"
                ));
    }

    public Usuario actualizar(Long id, Usuario usuario) {
        usuario.setId(id);
        return repository.save(usuario);
    }

    public void eliminar(Long id) {
        repository.deleteById(id);
    }

    // Mapeo Entity -> DTO
    public UsuarioDto toDto(Usuario u) {
        if (u == null) return null;
        UsuarioDto dto = new UsuarioDto();
        dto.setId(u.getId());
        dto.setNombre(u.getNombre());
        dto.setCorreo(u.getCorreo());
        dto.setActivo(u.getActivo());
        Set<String> roles = u.getRoles()
                .stream()
                .map(Rol::getNombre)
                .collect(Collectors.toSet());

        dto.setRoles(roles);
        return dto;
    }

    @Transactional
    public Usuario crearDesdeDto(UsuarioCreateDto dto) {
        if (repository.existsByCorreo(dto.getCorreo())) {
            throw new ConfictException("El correo ya está registrado");
        }

        Usuario u = new Usuario();
        u.setNombre(dto.getNombre());
        u.setCorreo(dto.getCorreo());
        //u.setPassword(dto.getPassword());
        u.setPassword(passwordEncoder.encode(dto.getPassword()));
        u.setActivo(dto.getActivo() != null ? dto.getActivo() : true);

        u.setRoles(new HashSet<>());

        if (dto.getRoles() != null) {
            for (String nombreRol : dto.getRoles()) {
                Rol rol = rolRepository.findByNombre(nombreRol)
                        .orElseGet(() -> rolRepository.save(new Rol(nombreRol)));
                u.getRoles().add(rol);
            }
        }

        return repository.save(u);
    }

}
