package com.ikernel.service;

import com.ikernel.dto.ActividadDTO;
import com.ikernel.entity.Actividad;
import com.ikernel.repository.ActividadRepository;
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
    ModelMapper modelMapper;

    public List<ActividadDTO> listarTodas (){
        return actividadRepository.findAll().stream().map(entity -> modelMapper.map(entity, ActividadDTO.class)).collect(Collectors.toList());
    }

    public ActividadDTO crearActividad(ActividadDTO actividadDTO){
        Actividad actividadGuardada = actividadRepository.save(modelMapper.map(actividadDTO, Actividad.class));
        return modelMapper.map(actividadGuardada, ActividadDTO.class);
    }
}
