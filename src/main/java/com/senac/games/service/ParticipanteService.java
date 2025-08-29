package com.senac.games.service;

import com.senac.games.dto.request.PartipanteDTORequest;
import com.senac.games.dto.response.ParticipanteDTOResponse;
import com.senac.games.entity.Participante;
import com.senac.games.repository.ParticipanteRepository;
import org.modelmapper.ModelMapper;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;

@Service
public class ParticipanteService {

    private final ParticipanteRepository participanteRepository;
    @Autowired
    private ModelMapper modelMapper;

    public ParticipanteService(ParticipanteRepository participanteRepository){
        this.participanteRepository = participanteRepository;
    }

    public List<Participante> listarParticipantes(){
        return this.participanteRepository.findAll();
    }

    public Participante listarPorParticipanteId(Integer participanteId) {
        return this.participanteRepository.findById(participanteId).orElse(null);

    }

    public ParticipanteDTOResponse criarParticipante(PartipanteDTORequest participanteDTOrequest) {

        Participante participante = modelMapper.map(participanteDTOrequest, Participante.class);

        Participante participanteSave = this.participanteRepository.save(participante);

        ParticipanteDTOResponse participanteDTOResponse = modelMapper.map(participanteSave, ParticipanteDTOResponse.class);

        return participanteDTOResponse;
    }

    public boolean deletarParticipante(Integer participanteId) {
        if (participanteRepository.existsById(participanteId)) {
            participanteRepository.deleteById(participanteId);
            return true;
        }
        return false;
    }

}
