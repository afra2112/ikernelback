package com.ikernel.controller;

import com.ikernel.config.Jwt;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Email;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.EmailRepository;
import com.ikernel.repository.UsuarioRepository;
import com.ikernel.service.EmailService;
import com.ikernel.service.UsuarioService;
import lombok.RequiredArgsConstructor;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.authentication.AuthenticationManager;
import org.springframework.security.authentication.BadCredentialsException;
import org.springframework.security.authentication.UsernamePasswordAuthenticationToken;
import org.springframework.security.core.Authentication;
import org.springframework.security.core.context.SecurityContextHolder;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.Map;

@RestController
@RequestMapping("/api/public")
@RequiredArgsConstructor
public class PublicController {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    UsuarioRepository repository;

    @Autowired
    EmailRepository emailRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @Autowired
    Jwt jtw;

    @PostMapping("/login")
    public Map<String, String> login(@RequestBody Map<String, String> req) {
        var usuario = repository.findByEmail(req.get("email"))
                .orElseThrow(() -> new RuntimeException("Usuario no encontrado"));

        if (!passwordEncoder.matches(req.get("password"), usuario.getPassword()))
            throw new RuntimeException("Contraseña incorrecta");

        String token = jtw.generarToken(usuario.getEmail());
        return Map.of("token", token);
    }

    @GetMapping("/usuario-logueado")
    public ResponseEntity<UsuarioDTO> obtenerUsuarioLogueado(Authentication authentication) {
        if (authentication == null || !authentication.isAuthenticated()) {
            System.out.println("se perdio la auth");
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED).build();
        }
        return ResponseEntity.ok(usuarioService.obtenerPorEmail(authentication.getName()));
    }

    @Autowired
    private EmailService emailService;

    @PostMapping("/enviar-pqrs")
    public ResponseEntity<String> enviarCorreo(@RequestBody Map<String, String> data) {
        String emailOrigen = data.get("emailOrigen");
        String emailDestino = data.get("emailDestino");
        String asunto = data.get("asunto");
        String mensaje = data.get("mensaje");
        String nombre = data.get("nombre");

        emailService.enviarCorreoPqrs(nombre, emailOrigen, emailDestino, asunto, mensaje);

        for (String emailCordi : emailService.obtenerCorreosCoordinadores()){
            Email correo = new Email();
            correo.setEmailOrigen(emailOrigen);
            correo.setEmailDestino(emailCordi);
            correo.setAsunto(asunto);
            correo.setMensaje(mensaje);
            correo.setFecha(LocalDateTime.now());
            emailRepository.save(correo);
        }

        return ResponseEntity.ok("Correo enviado correctamente");
    }
}
