package com.istlc.backend.LFGL20260227_usuario.rol;

import com.istlc.backend.LFGL20260227_usuario.rol.entity.Rol;
import com.istlc.backend.LFGL20260227_usuario.rol.repository.RolRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;

@Component
public class DataSeeder implements CommandLineRunner {

    private final RolRepository rolRepository;

    public DataSeeder(RolRepository rolRepository) {
        this.rolRepository = rolRepository;
    }

    @Override
    public void run(String... args) {
        rolRepository.findByNombre("ADMIN").orElseGet(() -> rolRepository.save(new Rol("ADMIN")));
        rolRepository.findByNombre("USER").orElseGet(() -> rolRepository.save(new Rol("USER")));
    }
}
