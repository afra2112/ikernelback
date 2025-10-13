package com.ikernel.service;

import com.ikernel.dto.ProyectoDTO;
import com.ikernel.entity.Proyecto;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.ProyectoRepository;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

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

    public ProyectoDTO cargarDetalleProyecto(Long idProyecto) {
        Proyecto proyecto = proyectoRepository.findById(idProyecto).orElseThrow();
        //aqui simplemente obtengo el size de las actividades en cada etapa solo para forzar la carga de relaciones para que modelmapper las vea
        proyecto.getEtapas().forEach(etapa -> etapa.getActividades().size());
        return modelMapper.map(proyecto, ProyectoDTO.class);
    }

    public List<ProyectoDTO> listarProyectos() {
        return proyectoRepository.findAllByOrderByFechaInicioDesc().stream().map(proyecto -> modelMapper.map(proyecto, ProyectoDTO.class)).collect(Collectors.toList());
    }

    public void asignarDesarrolladores(Long idProyecto, List<Long> idsDesarrolladores) {
        Proyecto proyecto = proyectoRepository.findById(idProyecto).orElseThrow();
        List<Usuario> nuevosDesarrolladores = usuarioRepository.findAllById(idsDesarrolladores);

        proyecto.getDesarrolladores().addAll(nuevosDesarrolladores);

        proyectoRepository.save(proyecto);
        System.out.println("salio de el servicio. proyecto: " + idProyecto + ". desarrolladores: " + idsDesarrolladores);
    }
}
