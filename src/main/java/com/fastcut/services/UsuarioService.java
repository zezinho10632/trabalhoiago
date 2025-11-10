package com.fastcut.services;

import java.util.List;
import java.util.Optional;
import java.util.UUID;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

import com.fastcut.entities.Usuario;
import com.fastcut.repositories.UsuarioRepository;

@Service
public class UsuarioService {

    @Autowired
    private UsuarioRepository usuarioRepository;

    @Autowired
    private PasswordEncoder passwordEncoder;

    public Optional<Usuario> findById(UUID id) {
        return usuarioRepository.findById(id);
    }

    public List<Usuario> findAll() {
        return usuarioRepository.findAll();
    }

    public Usuario save(Usuario usuario) {
        // Garantir criptografia BCrypt ao criar usuário
        if (usuario.getSenha() != null && !isBcrypt(usuario.getSenha())) {
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        }
        return usuarioRepository.save(usuario);
    }

    public Usuario update(Usuario usuario) {
        // Garantir criptografia BCrypt ao atualizar senha
        if (usuario.getSenha() != null && !isBcrypt(usuario.getSenha())) {
            usuario.setSenha(passwordEncoder.encode(usuario.getSenha()));
        }
        return usuarioRepository.save(usuario);
    }

    public void delete(UUID id) {
        usuarioRepository.deleteById(id);
    }

    private boolean isBcrypt(String senha) {
        // Hashes BCrypt normalmente começam com $2a, $2b ou $2y
        return senha.startsWith("$2a") || senha.startsWith("$2b") || senha.startsWith("$2y");
    }
}