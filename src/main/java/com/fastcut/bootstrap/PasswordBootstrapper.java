package com.fastcut.bootstrap;

import com.fastcut.entities.Usuario;
import com.fastcut.repositories.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.stereotype.Component;
import org.springframework.transaction.annotation.Transactional;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.beans.factory.annotation.Value;

import java.util.List;

@Component
public class PasswordBootstrapper implements CommandLineRunner {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    @Value("${fastcut.bootstrap.override-admin-password:true}")
    private boolean overrideAdminPassword;

    @Value("${fastcut.admin.password:admin123}")
    private String adminDefaultPassword;

    public PasswordBootstrapper(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    @Override
    @Transactional
    public void run(String... args) {
        List<Usuario> usuarios = usuarioRepository.findAll();
        boolean updated = false;

        // Encode any plaintext passwords to bcrypt
        for (Usuario u : usuarios) {
            String senha = u.getSenha();
            if (senha != null && !senha.startsWith("$2")) { // bcrypt hashes start with $2a/$2b/$2y
                u.setSenha(passwordEncoder.encode(senha));
                updated = true;
            }
        }

        // Ensure admin has the configured default password (hashed)
        if (overrideAdminPassword) {
            for (Usuario u : usuarios) {
                if ("admin@barbearia.com".equalsIgnoreCase(u.getEmail())) {
                    String currentHash = u.getSenha();
                    // Only update if it doesn't match the desired admin password
                    if (currentHash == null || !passwordEncoder.matches(adminDefaultPassword, currentHash)) {
                        u.setSenha(passwordEncoder.encode(adminDefaultPassword));
                        updated = true;
                    }
                    break;
                }
            }
        }

        if (updated) {
            usuarioRepository.saveAll(usuarios);
        }
    }
}