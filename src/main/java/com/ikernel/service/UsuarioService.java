package com.ikernel.service;

import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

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
}
