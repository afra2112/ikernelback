package com.ikernel.controller;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.dto.ProyectoDTO;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Email;
import com.ikernel.entity.Usuario;
import com.ikernel.service.EmailService;
import com.ikernel.service.ProyectoService;
import com.ikernel.service.UsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    EmailService emailService;

    @Autowired
    ModelMapper modelMapper;

    @PostMapping("/nuevo")
    public ResponseEntity<UsuarioDTO> crearUsuario(@RequestBody UsuarioDTO usuarioDTO) {
        return ResponseEntity.ok(usuarioService.registrarUsuario(usuarioDTO));
    }

    @GetMapping("/desarrolladores")
    public ResponseEntity<List<UsuarioDTO>> obtenerDesarrolladores() {
        return ResponseEntity.ok(usuarioService.obtenerPorRol(RolesEnum.DESARROLLADOR));
    }

    @PostMapping("/correo/enviar")
    public ResponseEntity<String> enviarCorreo(@RequestBody Map<String, String> data) {
        String emailOrigen = data.get("emailOrigen");
        String emailDestino = data.get("emailDestino");
        String asunto = data.get("asunto");
        String mensaje = data.get("mensaje");

        Email correo = new Email();
        correo.setEmailOrigen(emailOrigen);
        correo.setEmailDestino(emailDestino);
        correo.setAsunto(asunto);
        correo.setMensaje(mensaje);
        correo.setFecha(LocalDateTime.now());
        emailService.registrarCorreo(correo);

        return ResponseEntity.ok("Correo enviado correctamente");
    }

    @GetMapping("/correo/recibidos/{email}")
    public ResponseEntity<List<Email>> obtenerCorreosRecibidosPorUsuario(@PathVariable String email) {
        return ResponseEntity.ok(emailService.obtenerCorreosRecibidosPorUsuario(email));
    }

    @GetMapping("/correo/enviados/{email}")
    public ResponseEntity<List<Email>> obtenerCorreosEnviadosPorUsuario(@PathVariable String email) {
        return ResponseEntity.ok(emailService.obtenerCorreosEnviadosPorUsuario(email));
    }

    @GetMapping("/correo/papelera/{email}")
    public ResponseEntity<List<Email>> obtenerCorreosPapelera(@PathVariable String email) {
        return ResponseEntity.ok(emailService.obtenerEmailsBorrados(email));
    }

    @PostMapping("/correo/borrar/{idEmail}")
    public void borrarEmail(@PathVariable Long idEmail) {
        emailService.borrarEmail(idEmail);
    }

    @PostMapping("/correo/recuperar/{idEmail}")
    public void recuperarEmail(@PathVariable Long idEmail) {
        emailService.recuperarEmail(idEmail);
    }
}
