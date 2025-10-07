package com.ikernel.service;

import com.ikernel.dto.ProyectoDTO;
import com.ikernel.entity.Proyecto;
import com.ikernel.repository.ProyectoRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoService {

    @Autowired
    ProyectoRepository proyectoRepository;

    @Autowired
    ModelMapper modelMapper;

    public ProyectoDTO crearProyecto(ProyectoDTO proyectoDTO) {
        Proyecto proyecto = proyectoRepository.save(modelMapper.map(proyectoDTO, Proyecto.class));
        return modelMapper.map(proyecto, ProyectoDTO.class);
    }

    public List<ProyectoDTO> listarProyectos() {
        return proyectoRepository.findAll().stream().map(entity -> modelMapper.map(entity, ProyectoDTO.class)).toList();
    }
}
