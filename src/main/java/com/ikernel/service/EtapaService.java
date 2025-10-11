package com.ikernel.service;

import com.ikernel.dto.EtapaDTO;
import com.ikernel.entity.Etapa;
import com.ikernel.repository.EtapaRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.stream.Collectors;

@Service
public class EtapaService {

    @Autowired
    EtapaRepository etapaRepository;

    @Autowired
    ModelMapper modelMapper;

    public List<EtapaDTO> listarEtapas(){
        return etapaRepository.findAll().stream().map(etapa -> modelMapper.map(etapa, EtapaDTO.class)).collect(Collectors.toList());
    }

    public EtapaDTO crearaEtapa(EtapaDTO etapaDTO){
        return modelMapper.map(etapaRepository.save(modelMapper.map(etapaDTO, Etapa.class)), EtapaDTO.class);
    }
}
