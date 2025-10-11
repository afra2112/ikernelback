package com.ikernel.controller;

import com.ikernel.dto.ProyectoDTO;
import com.ikernel.dto.UsuarioDTO;
import com.ikernel.entity.Proyecto;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.service.ProyectoService;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    @Autowired
    ProyectoService proyectoService;

    @Autowired
    ProyectoRepository proyectoRepository;

    @Autowired
    ModelMapper modelMapper;

    @GetMapping("/")
    public ResponseEntity<List<ProyectoDTO>> obtenerTodos() {
        return ResponseEntity.ok(proyectoService.listarProyectos());
    }

    @GetMapping("/{idProyecto}")
    public ResponseEntity<ProyectoDTO> obtenerDetalle(@PathVariable Long idProyecto) {
        return ResponseEntity.ok(modelMapper.map(proyectoRepository.findById(idProyecto).orElseThrow(), ProyectoDTO.class));
    }

    @PostMapping("/nuevo")
    public ResponseEntity<ProyectoDTO> crearActividad(@RequestBody ProyectoDTO proyectoDTO) {
        return ResponseEntity.ok(proyectoService.crearProyecto(proyectoDTO));
    }

    @PatchMapping("/asignar-desarrolladores/{idProyecto}")
    public void asignarDesarrolladores(@PathVariable Long idProyecto, @RequestBody List<Long> idsDesarrolladores) {
        proyectoService.asignarDesarrolladores(idProyecto, idsDesarrolladores);
    }
}
