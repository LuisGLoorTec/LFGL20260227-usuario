package com.istlc.backend.LFGL20260227_usuario.usuario.controller;


import com.istlc.backend.LFGL20260227_usuario.usuario.dto.UsuarioCreateDto;
import com.istlc.backend.LFGL20260227_usuario.usuario.dto.UsuarioDto;
import com.istlc.backend.LFGL20260227_usuario.usuario.entity.Usuario;
import com.istlc.backend.LFGL20260227_usuario.usuario.service.UsuarioService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

import jakarta.validation.Valid;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    private final UsuarioService service;

    public UsuarioController(UsuarioService service) {
        this.service = service;
    }

    //POST con DTO
    @PostMapping
    public UsuarioDto crear(@Valid @RequestBody UsuarioCreateDto dto) {
        return service.toDto(service.crearDesdeDto(dto));
    }

    // GET devuelve DTOs
    @GetMapping
    public List<UsuarioDto> listar() {
        return service.listar()
                .stream()
                .map(service::toDto)
                .toList();
    }

    // GET por id devuelve DTO
    @GetMapping("/{id}")
    public UsuarioDto obtener(@PathVariable Long id) {
        return service.toDto(service.obtener(id));
    }

    @PutMapping("/{id}")
    public Usuario actualizar(@PathVariable Long id, @RequestBody Usuario usuario) {
        return service.actualizar(id, usuario);
    }

    @DeleteMapping("/{id}")
    public void eliminar(@PathVariable Long id) {
        service.eliminar(id);
    }
}