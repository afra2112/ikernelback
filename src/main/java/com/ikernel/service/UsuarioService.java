package com.ikernel.service;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class UsuarioService {

    @Autowired
    UsuarioRepository userRepository;

    @Autowired
    ModelMapper modelMapper;

    public UsuarioDTO registrarUsuario(UsuarioDTO usuarioDTO) {
        Usuario entity = userRepository.save(modelMapper.map(usuarioDTO, Usuario.class));
        return modelMapper.map(entity, UsuarioDTO.class);
    }

    public UsuarioDTO obtenerPorEmail(String email) {
        Usuario entity = userRepository.findByEmail(email).orElseThrow();
        return modelMapper.map(entity, UsuarioDTO.class);
    }

    public List<UsuarioDTO> obtenerPorRol(RolesEnum rol){
        return userRepository.findByRolAndHabilitadoTrue(rol).stream().map(
                usuario -> modelMapper.map(usuario, UsuarioDTO.class)).toList();
    }
}
