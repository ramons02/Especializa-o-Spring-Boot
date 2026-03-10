package com.especializando.demo.controller;

import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RestController;

import com.especializando.demo.model.Usuarios;
import com.especializando.demo.security.JwtUtil;
import com.especializando.demo.service.UsuarioService;

import java.util.Map;
import java.util.Optional;

import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;


@RestController
@RequestMapping("/auth")
public class AuthController {
    
    private final UsuarioService usuarioService;
    
    
    public AuthController(UsuarioService usuarioService) {
        this.usuarioService = usuarioService;
    }
    
    @PostMapping("/registrer")
    public ResponseEntity<?> registrar(@RequestBody Map<String, String> request) {
        Usuarios usuario = usuarioService.criarUsuario(request.get("username"), request.get("password"));
        return ResponseEntity.ok().body(usuario);
       
    }
    
    @PostMapping("/login")
    public ResponseEntity<?> login(@RequestBody Map<String, String> request) {
         Optional<Usuarios> usuario = usuarioService.buscarPorUsername(request.get("username"));
  
         if (usuario.isPresent() && usuario.get().getPassword().equals(request.get("password"))) {
             String token = JwtUtil.generateToken(usuario.get().getUsername());
             return ResponseEntity.ok(Map.of("token", token));
         } else {
             return ResponseEntity.status(401).body("Credenciais inválidas");
         }
        }
}
