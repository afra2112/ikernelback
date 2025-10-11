package com.ikernel.controller;

import com.ikernel.dto.EtapaDTO;
import com.ikernel.service.EtapaService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/proyectos/etapas")
public class EtapaController {

    @Autowired
    EtapaService etapaService;

    @GetMapping("/")
    public ResponseEntity<List<EtapaDTO>> listarEtapas(){
        return ResponseEntity.ok(etapaService.listarEtapas());
    }

    @PostMapping("/")
    public ResponseEntity<EtapaDTO> crearEtapa(@RequestBody EtapaDTO etapaDTO){
        return ResponseEntity.ok(etapaService.crearaEtapa(etapaDTO));
    }
}
