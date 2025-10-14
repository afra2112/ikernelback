package com.ikernel.controller;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.dto.ActividadDTO;
import com.ikernel.dto.ProyectoDTO;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Email;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.repository.UsuarioRepository;
import com.ikernel.service.EmailService;
import com.ikernel.service.ProyectoService;
import com.ikernel.service.UsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.security.crypto.password.PasswordEncoder;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.multipart.MultipartFile;

import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.nio.file.StandardCopyOption;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.util.List;
import java.util.Map;
import java.util.UUID;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    EmailService emailService;

    @Autowired
    ProyectoRepository proyectoRepository;

    @Autowired
    PasswordEncoder passwordEncoder;

    @PostMapping("/nuevo")
    public ResponseEntity<UsuarioDTO> crearUsuario(
            @RequestParam("nombre") String nombre,
            @RequestParam("apellido") String apellido,
            @RequestParam("password") String password,
            @RequestParam("fechaNacimiento") String fechaNacimiento,
            @RequestParam("identificacion") String identificacion,
            @RequestParam("direccion") String direccion,
            @RequestParam("profesion") String profesion,
            @RequestParam("especialidad") String especialidad,
            @RequestParam("rol") String rol,
            @RequestParam("email") String email,
            @RequestParam("telefono") String telefono,
            @RequestParam(value = "proyectoId", required = false) String proyectoId,
            @RequestParam(value = "foto", required = false) MultipartFile foto
    ) throws IOException {
        Usuario usuario = new Usuario();

        usuario.setNombre(nombre);
        usuario.setApellido(apellido);
        usuario.setNacimiento(LocalDate.parse(fechaNacimiento));
        usuario.setIdentificacion(identificacion);
        usuario.setDireccion(direccion);
        usuario.setProfesion(profesion);
        usuario.setRol(RolesEnum.valueOf(rol.toUpperCase()));
        usuario.setEmail(email);
        if(proyectoId != null && !proyectoId.isEmpty()){
            usuario.setProyectos(List.of(proyectoRepository.findById(Long.parseLong(proyectoId)).orElseThrow()));
        }
        usuario.setEspecialidad(especialidad);
        usuario.setPassword(passwordEncoder.encode(password));

        if (foto != null){
            String nombreArchivo = UUID.randomUUID().toString() + "_" + foto.getOriginalFilename();
            Path rutaFoto = Paths.get("imagenes").resolve(nombreArchivo);

            Files.copy(foto.getInputStream(), rutaFoto, StandardCopyOption.REPLACE_EXISTING);

            usuario.setFoto(nombreArchivo);
        }

        emailService.enviarCorreoPqrs(nombre, email, telefono, "Bienvenido a tu nueva empresa.", "Tus credenciales de acceso a la plataforma son: Email: "+email+". Constrasena: "+password+".");
        return ResponseEntity.ok(usuarioService.registrarUsuario(usuario));
    }

    @GetMapping("/desarrolladores")
    public ResponseEntity<List<UsuarioDTO>> obtenerDesarrolladores() {
        return ResponseEntity.ok(usuarioService.obtenerPorRolYHabilitado(RolesEnum.DESARROLLADOR));
    }

    @GetMapping("/desarrolladores/todos")
    public ResponseEntity<List<UsuarioDTO>> obtenerDesarrolladoresTodos() {
        return ResponseEntity.ok(usuarioService.obtenerPorRol(RolesEnum.DESARROLLADOR));
    }

    @GetMapping("/desarrolladores-disponibles/{idProyecto}")
    public ResponseEntity<List<UsuarioDTO>> obtenerDesarrolladoresDisponibles(@PathVariable Long idProyecto) {
        return ResponseEntity.ok(usuarioService.obtenerDesarrolladoresDisponibles(idProyecto));
    }

    @PatchMapping("/desarrolladores/habilitar/{idDesarrollador}")
    public ResponseEntity<UsuarioDTO> deshabilitarDesarrollador(@PathVariable Long idDesarrollador, @RequestParam boolean habilitar) {
        return ResponseEntity.ok(usuarioService.habilitarDesarrollador(idDesarrollador, habilitar));
    }

    @GetMapping("/{idUsuario}")
    public ResponseEntity<Usuario> obtenerCorreosPapelera(@PathVariable Long idUsuario) {
        return ResponseEntity.ok(usuarioRepository.findById(idUsuario).orElseThrow());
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
