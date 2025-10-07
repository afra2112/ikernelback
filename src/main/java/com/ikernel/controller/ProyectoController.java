package com.ikernel.controller;

import com.ikernel.dto.ActividadDTO;
import com.ikernel.dto.ProyectoDTO;
import com.ikernel.service.ActividadService;
import com.ikernel.service.ProyectoService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos")
public class ProyectoController {

    @Autowired
    ProyectoService proyectoService;

    @GetMapping("/")
    public ResponseEntity<List<ProyectoDTO>> obtenerTodas() {
        return ResponseEntity.ok(proyectoService.listarProyectos());
    }

    @PostMapping("/nuevo")
    public ResponseEntity<ProyectoDTO> crearActividad(@RequestBody ProyectoDTO proyectoDTO) {
        return ResponseEntity.ok(proyectoService.crearProyecto(proyectoDTO));
    }
}
