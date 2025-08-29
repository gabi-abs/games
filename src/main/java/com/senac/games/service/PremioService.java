package com.senac.games.service;

import com.senac.games.dto.request.PremioDTORequest;
import com.senac.games.dto.response.PremioDTOResponse;
import com.senac.games.entity.Premio;
import com.senac.games.repository.PremioRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class PremioService {

    private final PremioRepository premioRepository;
    @Autowired
    private ModelMapper modelMapper;

    public PremioService(PremioRepository premioRepository){

        this.premioRepository = premioRepository;
    }

    public List<Premio> listarPremio(){
        return this.premioRepository.findAll();
    }

    public Premio listarPorPremioId(Integer premioId){
        return this.premioRepository.findById(premioId).orElse(null);
    }

    public PremioDTOResponse criarPremio(PremioDTORequest premioDTOrequest) {

        Premio premio = modelMapper.map(premioDTOrequest, Premio.class);

        Premio premioSave = this.premioRepository.save(premio);

        PremioDTOResponse premioDTOResponse = modelMapper.map(premioSave, PremioDTOResponse.class);

        return premioDTOResponse;
    }

    public boolean deletarPremio(Integer premioId) {
        if (premioRepository.existsById(premioId)) {
            premioRepository.deleteById(premioId);
            return true;
        }
        return false;
    }
}
