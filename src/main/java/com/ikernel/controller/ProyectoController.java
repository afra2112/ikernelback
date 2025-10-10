package com.ikernel.controller;

import com.ikernel.dto.ProyectoDTO;
import com.ikernel.entity.Proyecto;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.service.ProyectoService;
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

    @GetMapping("/")
    public ResponseEntity<List<Proyecto>> obtenerTodos() {
        return ResponseEntity.ok(proyectoService.listarProyectos());
    }

    @GetMapping("/{idProyecto}")
    public ResponseEntity<Proyecto> obtenerDetalle(@PathVariable Long idProyecto) {
        return ResponseEntity.ok(proyectoRepository.findById(idProyecto).orElseThrow());
    }

    @PostMapping("/nuevo")
    public ResponseEntity<ProyectoDTO> crearActividad(@RequestBody ProyectoDTO proyectoDTO) {
        return ResponseEntity.ok(proyectoService.crearProyecto(proyectoDTO));
    }
}
