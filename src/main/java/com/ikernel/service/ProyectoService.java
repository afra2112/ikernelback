package com.ikernel.service;

import com.ikernel.dto.ProyectoDTO;
import com.ikernel.entity.Proyecto;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ProyectoService {

    @Autowired
    ProyectoRepository proyectoRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    ModelMapper modelMapper;

    public ProyectoDTO crearProyecto(ProyectoDTO proyectoDTO) {
        Proyecto proyecto = modelMapper.map(proyectoDTO, Proyecto.class);
        proyecto.setLider(usuarioRepository.findById(proyectoDTO.getIdLider()).orElseThrow());
        proyecto.setDesarrolladores(usuarioRepository.findAllById(proyectoDTO.getDesarrolladoresIds()));
        proyectoRepository.save(proyecto);

        return modelMapper.map(proyecto, ProyectoDTO.class);
    }

    public List<Proyecto> listarProyectos() {
        return proyectoRepository.findAllByOrderByFechaInicioDesc();
    }
}
