package com.istlc.backend.LFGL20260227_usuario.auth.controller;

import com.istlc.backend.LFGL20260227_usuario.auth.dto.LoginRequest;
import com.istlc.backend.LFGL20260227_usuario.auth.dto.LoginResponse;
import com.istlc.backend.LFGL20260227_usuario.auth.service.JwtService;
import com.istlc.backend.LFGL20260227_usuario.usuario.entity.Usuario;
import com.istlc.backend.LFGL20260227_usuario.usuario.repository.UsuarioRepository;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.util.Set;
import java.util.stream.Collectors;

@RestController
@RequestMapping("/api/auth")
public class AuthController {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;

    public AuthController(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder, JwtService jwtService) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
        this.jwtService = jwtService;
    }

    @PostMapping("/login")
    public LoginResponse login(@RequestBody LoginRequest req) {

        Usuario u = usuarioRepository.findByCorreo(req.getCorreo())
                .orElseThrow(() -> new RuntimeException("Credenciales inválidas"));

        if (!passwordEncoder.matches(req.getPassword(), u.getPassword())) {
            throw new RuntimeException("Credenciales inválidas");
        }

        Set<String> roles = u.getRoles().stream().map(r -> r.getNombre()).collect(Collectors.toSet());
        String token = jwtService.generateToken(u.getCorreo(), roles.stream().toList());

        return new LoginResponse(token, roles);
    }
}
