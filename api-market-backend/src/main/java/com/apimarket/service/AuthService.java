package com.apimarket.service;

import com.apimarket.model.Usuario;
import com.apimarket.repository.UsuarioRepository;
import com.apimarket.security.dto.AuthResponse;
import com.apimarket.security.dto.LoginRequest;
import com.apimarket.security.dto.RegistroRequest;
import com.apimarket.security.jws.JwtService;
import lombok.RequiredArgsConstructor;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class AuthService {
    
    private final UsuarioRepository usuarioRepository;
    private final PasswordEncoder passwordEncoder;
    private final JwtService jwtService;
    private final AuthenticationManager authenticationManager;
    
    public AuthResponse registrar(RegistroRequest request) {
        if (usuarioRepository.existsByEmail(request.getEmail())) {
            throw new RuntimeException("El email ya está registrado");
        }
        
        Usuario usuario = new Usuario();
        usuario.setEmail(request.getEmail());
        usuario.setPassword(passwordEncoder.encode(request.getPassword()));
        usuario.setNombre(request.getNombre());
        usuario.setApellido(request.getApellido());
        
        if (request.getRol() != null) {
            usuario.setRol(Usuario.Rol.valueOf(request.getRol().toUpperCase()));
        }
        
        usuarioRepository.save(usuario);
        
        String jwtToken = jwtService.generateToken(usuario);
        
        // CORRECCIÓN: Usar builder correctamente
        return AuthResponse.builder()
                .token(jwtToken)
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .rol(usuario.getRol().name())
                .saldo(usuario.getSaldo())
                .build();
    }
    
    public AuthResponse login(LoginRequest request) {
        authenticationManager.authenticate(
            new UsernamePasswordAuthenticationToken(
                request.getEmail(),
                request.getPassword()
            )
        );
        
        Usuario usuario = usuarioRepository.findByEmail(request.getEmail())
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));
        
        String jwtToken = jwtService.generateToken(usuario);
        
        // CORRECCIÓN: Quitar el casteo incorrecto a Object
        return AuthResponse.builder()
                .token(jwtToken)
                .id(usuario.getId())
                .email(usuario.getEmail())
                .nombre(usuario.getNombre())
                .apellido(usuario.getApellido())
                .rol(usuario.getRol().name())
                .saldo(usuario.getSaldo())
                .build();
    }
}