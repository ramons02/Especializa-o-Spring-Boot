package com.especializando.demo.service;

import org.springframework.stereotype.Service;
import java.util.Optional;

import org.springframework.security.crypto.password.PasswordEncoder;

import com.especializando.demo.model.Usuarios;
import com.especializando.demo.repository.UsuarioRepository;

@Service
public class UsuarioService {

    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;

    public UsuarioService(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder) {
        this.usuarioRepository = usuarioRepository;
        this.passwordEncoder = passwordEncoder;
    }

    public Usuarios criarUsuario(String username, String password) {

        String senhaCriptografada = passwordEncoder.encode(password);

        Usuarios usuario = new Usuarios();
        usuario.setUsername(username);
        usuario.setPassword(senhaCriptografada);

        return usuarioRepository.save(usuario);
    }

    public Optional<Usuarios> buscarPorUsername(String username) {
        return usuarioRepository.findByUsername(username);
    }
}