package com.ikernel.service;

import com.ikernel.dto.ActividadDTO;
import com.ikernel.entity.Actividad;
import com.ikernel.entity.Usuario;
import com.ikernel.repository.ActividadRepository;
import com.ikernel.repository.EtapaRepository;
import com.ikernel.repository.UsuarioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class ActividadService {

    @Autowired
    ActividadRepository actividadRepository;

    @Autowired
    UsuarioRepository usuarioRepository;

    @Autowired
    EtapaRepository etapaRepository;

    @Autowired
    ModelMapper modelMapper;

    public List<ActividadDTO> listarTodas (){
        return actividadRepository.findAll().stream().map(entity -> modelMapper.map(entity, ActividadDTO.class)).collect(Collectors.toList());
    }

    public List<ActividadDTO> listarPorDesarrollador(Long idDesarrollador){
        return actividadRepository.findByDesarrollador(usuarioRepository.findById(idDesarrollador).orElseThrow()).stream().map(actividad -> modelMapper.map(actividad, ActividadDTO.class)).collect(Collectors.toList());
    }

    public ActividadDTO crearActividad(ActividadDTO actividadDTO){
        Actividad entidad = modelMapper.map(actividadDTO, Actividad.class);
        entidad.setDesarrollador(usuarioRepository.findById(actividadDTO.getDesarrollador().getIdUsuario()).orElseThrow());
        entidad.setEtapa(etapaRepository.findById(actividadDTO.getIdEtapa()).orElseThrow());

        return modelMapper.map(actividadRepository.save(entidad), ActividadDTO.class);
    }
}
