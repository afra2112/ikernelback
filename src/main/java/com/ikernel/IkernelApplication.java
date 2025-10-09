package com.ikernel;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.UsuarioRepository;
import org.springframework.boot.CommandLineRunner;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.annotation.Bean;
import org.springframework.security.crypto.password.PasswordEncoder;

import java.time.LocalDate;

@SpringBootApplication
public class IkernelApplication {

	public static void main(String[] args) {
		SpringApplication.run(IkernelApplication.class, args);
	}

    @Bean
    CommandLineRunner commandLineRunner(UsuarioRepository usuarioRepository, PasswordEncoder passwordEncoder){
       return args -> {
           if(usuarioRepository.findByEmail("andres@gmail.com").isEmpty()){
               Usuario usuario = new Usuario();

               usuario.setApellido("Ramirez");
               usuario.setNombre("Andres");
               usuario.setFoto("");
               usuario.setEmail("andres@gmail.com");
               usuario.setDireccion("calle x n x - x");
               usuario.setEspecialidad("Backend");
               usuario.setHabilitado(true);
               usuario.setNacimiento(LocalDate.of(2025, 6, 5));
               usuario.setPassword(passwordEncoder.encode("andres1234"));
               usuario.setProfesion("Desarrollador");
               usuario.setRol(RolesEnum.DESARROLLADOR);

               usuarioRepository.save(usuario);
           }

           if(usuarioRepository.findByEmail("coordinador@gmail.com").isEmpty()){
               Usuario usuario = new Usuario();

               usuario.setApellido("agudelo");
               usuario.setNombre("Felipe");
               usuario.setFoto("");
               usuario.setEmail("coordinador@gmail.com");
               usuario.setDireccion("calle x n x - x");
               usuario.setEspecialidad("Coordinacion de proyectos");
               usuario.setHabilitado(true);
               usuario.setNacimiento(LocalDate.of(2025, 6, 5));
               usuario.setPassword(passwordEncoder.encode("coordinador1234"));
               usuario.setProfesion("Coordinador");
               usuario.setRol(RolesEnum.COORDINADOR);

               usuarioRepository.save(usuario);
           }

           if(usuarioRepository.findByEmail("lider@gmail.com").isEmpty()){
               Usuario usuario = new Usuario();

               usuario.setApellido("Lider");
               usuario.setNombre("Juan");
               usuario.setFoto("");
               usuario.setEmail("lider@gmail.com");
               usuario.setDireccion("calle x n x - x");
               usuario.setEspecialidad("Lider de proyectos");
               usuario.setHabilitado(true);
               usuario.setNacimiento(LocalDate.of(2025, 6, 5));
               usuario.setPassword(passwordEncoder.encode("lider1234"));
               usuario.setProfesion("Lider de gerencia");
               usuario.setRol(RolesEnum.LIDER);

               usuarioRepository.save(usuario);
           }
       };
    }
}
