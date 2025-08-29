package com.senac.games.service;

import com.senac.games.dto.request.PatrocinadorDTORequest;
import com.senac.games.dto.response.PatrocinadorDTOResponse;
import com.senac.games.entity.Patrocinador;
import com.senac.games.repository.PatrocinadorRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PatrocinadorService {

    private final PatrocinadorRepository patrocinadorRepository;

    @Autowired
    private ModelMapper modelMapper;

    public PatrocinadorService(PatrocinadorRepository patrocinadorRepository) {
        this.patrocinadorRepository = patrocinadorRepository;
    }

    public List<Patrocinador> listarPatrocinadores(){
      return this.patrocinadorRepository.findAll();

    }

    public Patrocinador listarPorPatrocinadorId (Integer patrocinadorId) {
        return this.patrocinadorRepository.findById(patrocinadorId).orElse(null);
    }

    public PatrocinadorDTOResponse criarPatrocinador(PatrocinadorDTORequest patrocinadorDTOrequest){

        Patrocinador patrocinador = modelMapper.map(patrocinadorDTOrequest, Patrocinador.class);

        Patrocinador patrocinadorSave = this.patrocinadorRepository.save(patrocinador);

        PatrocinadorDTOResponse patrocinadorDTOResponse = modelMapper.map(patrocinadorSave, PatrocinadorDTOResponse.class);

        return patrocinadorDTOResponse;
    }

    public boolean deletarPatrocinador(Integer patrocinadorId) {
        if (patrocinadorRepository.existsById(patrocinadorId)) {
            patrocinadorRepository.deleteById(patrocinadorId);
            return true;
        }
        return false;
    }


}
