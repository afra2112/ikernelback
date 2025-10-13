package com.ikernel.controller;

import com.ikernel.dto.ActividadDTO;
import com.ikernel.service.ActividadService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos/actividades")
public class ActividadController {

    @Autowired
    ActividadService actividadService;

    @GetMapping("/")
    public ResponseEntity<List<ActividadDTO>> obtenerTodas() {
        return ResponseEntity.ok(actividadService.listarTodas());
    }

    @PostMapping("/")
    public ResponseEntity<ActividadDTO> crearActividad(@RequestBody ActividadDTO actividadDTO) {
        System.out.println(actividadDTO);
        return ResponseEntity.ok(actividadService.crearActividad(actividadDTO));
    }
}
