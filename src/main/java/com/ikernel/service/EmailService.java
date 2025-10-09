package com.ikernel.service;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.entity.Email;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.EmailRepository;
import com.ikernel.repository.UsuarioRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.mail.SimpleMailMessage;
import org.springframework.mail.javamail.JavaMailSender;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class EmailService {

    @Autowired
    private JavaMailSender mailSender;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    EmailRepository emailRepository;

    public void enviarCorreoPqrs(String nombre, String email, String telefono, String asunto, String mensaje) {
        SimpleMailMessage correo = new SimpleMailMessage();
        correo.setFrom("no-reply@ikernel.com");
        correo.setTo("coordinador@ikernel.com");
        correo.setSubject("Nueva PQRS - " + asunto);
        correo.setText(
                "Nombre: " + nombre +
                        "\nCorreo: " + email +
                        "\nTeléfono: " + telefono +
                        "\n\nMensaje:\n" + mensaje
        );

        mailSender.send(correo);
    }

    public void registrarCorreo(Email email) {
        emailRepository.save(email);
    }

    public List<Email> obtenerCorreosRecibidosPorUsuario(String email){
        return emailRepository.findByEmailDestinoAndActivoOrderByFechaDesc(email, true);
    }

    public List<Email> obtenerCorreosEnviadosPorUsuario(String email){
        return emailRepository.findByEmailOrigenAndActivoOrderByFechaDesc(email, true);
    }

    public List<Email> obtenerEmailsBorrados(String email){
        return emailRepository.findByEmailDestinoAndActivoOrderByFechaDesc(email, false);
    }

    public void borrarEmail(Long idEmail){
        Email email = emailRepository.findById(idEmail).orElseThrow();
        email.setActivo(false);
        emailRepository.save(email);
    }

    public void recuperarEmail(Long idEmail){
        Email email = emailRepository.findById(idEmail).orElseThrow();
        email.setActivo(true);
        emailRepository.save(email);
    }

    public List<String> obtenerCorreosCoordinadores(){
        return usuarioRepository.findByRolAndHabilitadoTrue(RolesEnum.COORDINADOR).stream().map(Usuario::getEmail).toList();
    }
}
