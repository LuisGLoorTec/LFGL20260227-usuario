package com.istlc.backend.LFGL20260227_usuario.auth.seed;

import com.istlc.backend.LFGL20260227_usuario.rol.entity.Rol;
import com.istlc.backend.LFGL20260227_usuario.rol.repository.RolRepository;
import com.istlc.backend.LFGL20260227_usuario.usuario.entity.Usuario;
import com.istlc.backend.LFGL20260227_usuario.usuario.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;
import org.springframework.security.crypto.password.PasswordEncoder;
import java.util.HashSet;
import java.util.Set;
@Configuration
public class AdminSeeder {
    @Bean
    CommandLineRunner seedAdmin(UsuarioRepository usuarioRepo,
                                RolRepository rolRepo,
                                PasswordEncoder encoder) {
        return args -> {
            String correoAdmin = "admin@istlc.com";

            if (usuarioRepo.existsByCorreo(correoAdmin)) return;

            Rol adminRol = rolRepo.findByNombre("ADMIN")
                    .orElseGet(() -> rolRepo.save(new Rol("ADMIN")));

            Usuario admin = new Usuario();
            admin.setNombre("Administrador");
            admin.setCorreo(correoAdmin);
            admin.setActivo(true);

            // BCrypt
            admin.setPassword(encoder.encode("Admin123*"));

            Set<Rol> roles = new HashSet<>();
            roles.add(adminRol);
            admin.setRoles(roles);

            usuarioRepo.save(admin);

            System.out.println("Admin creado: " + correoAdmin + " / Admin123*");
        };
    }
}