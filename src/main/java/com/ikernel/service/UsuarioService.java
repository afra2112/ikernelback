package com.ikernel.service;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository userRepository;

    @Autowired
    ProyectoRepository proyectoRepository;

    @Autowired
    ModelMapper modelMapper;

    public UsuarioDTO registrarUsuario(Usuario usuario) {
        Usuario entity = userRepository.save(usuario);
        return modelMapper.map(entity, UsuarioDTO.class);
    }

    public UsuarioDTO obtenerPorEmail(String email) {
        Usuario entity = userRepository.findByEmail(email).orElseThrow();
        return modelMapper.map(entity, UsuarioDTO.class);
    }

    public List<UsuarioDTO> obtenerPorRolYHabilitado(RolesEnum rol){
        return userRepository.findByRolAndHabilitadoTrue(rol).stream().map(
                usuario -> modelMapper.map(usuario, UsuarioDTO.class)).toList();
    }

    public List<UsuarioDTO> obtenerPorRol(RolesEnum rol){
        return userRepository.findByRol(rol).stream().map(
                usuario -> modelMapper.map(usuario, UsuarioDTO.class)).toList();
    }

    public List<UsuarioDTO> obtenerDesarrolladoresDisponibles(Long idProyecto){
        return userRepository.obtenerDesarrolladoresDisponiblesEnProyecto(proyectoRepository.findById(idProyecto).orElseThrow()).stream().map(desarrollador -> modelMapper.map(desarrollador, UsuarioDTO.class)).collect(Collectors.toList());
    }

    public UsuarioDTO habilitarDesarrollador(Long idDesarrollador, boolean habilitar){
        Usuario usuario = userRepository.findById(idDesarrollador).orElseThrow();
        if(habilitar){
            usuario.setHabilitado(true);
        }
        if (!habilitar) {
            usuario.setHabilitado(false);
        }
        return modelMapper.map(userRepository.save(usuario), UsuarioDTO.class);
    }
}
