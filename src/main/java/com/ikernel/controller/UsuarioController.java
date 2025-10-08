package com.ikernel.controller;

import com.ikernel.config.enums.RolesEnum;
import com.ikernel.dto.ProyectoDTO;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Usuario;
import com.ikernel.service.ProyectoService;
import com.ikernel.service.UsuarioService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.security.core.Authentication;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/usuarios")
public class UsuarioController {

    @Autowired
    UsuarioService usuarioService;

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
}
